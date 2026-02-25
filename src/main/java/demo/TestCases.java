package demo;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import java.util.List;
import org.openqa.selenium.WebElement;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;


public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest()
    {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    
    public  void testCase01(){
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");
        String url = driver.getCurrentUrl();
        if(url.contains("leetcode"))
        System.out.println("Test Passed");
        else
        System.out.println("Test Failed");
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException {
    System.out.println("Start Test case: testCase02");

    // Step 1: Navigate to LeetCode homepage
    driver.get("https://leetcode.com/");

    // Step 2: Click on Questions link
    WebElement questionsLink = driver.findElement(By.xpath("//a[contains(@href,'problemset')]"));
    
   JavascriptExecutor js =
        (JavascriptExecutor) driver;

js.executeScript("arguments[0].click();", questionsLink);
    

    // Small wait for page load (since you are using implicit wait)
    Thread.sleep(3000);

    // Step 3: Verify URL contains "problemset"
    String currentUrl = driver.getCurrentUrl();
    if (currentUrl.contains("problemset")) {
        System.out.println("Navigation to Problem Set page successful");
    } else {
        System.out.println("Navigation Failed");
    }

    // Step 4: Get first 5 questions
    List<WebElement> questions = driver.findElements(By.xpath("//div[@class='w-full flex-1']//a[position()<=6]"));

    System.out.println("First 5 Questions:");

    for (int i = 1 ;i < 6; i++) {
        String title = questions.get(i).getText().trim();
        System.out.println((i) + ". " + title);
    }

    // Step 5: Validate first question is "Two Sum"
    String firstQuestion = questions.get(1).getText().trim();

//System.out.println(firstQuestion);
    if (firstQuestion.contains("Two Sum")) {
        System.out.println("First question verified as Two Sum - Test Passed");
    } else {
        System.out.println("First question is NOT Two Sum - Test Failed");
    }

    System.out.println("End Test case: testCase02");
}

public void testCase03() throws InterruptedException {

    System.out.println("Start Test case: testCase03");

    // Step 1: Ensure we are on problemset page
    driver.get("https://leetcode.com/problemset/");

    Thread.sleep(3000); // wait for page load

    // Step 2: Click on first problem (Two Sum)
    WebElement firstProblem = driver.findElement(
            By.xpath("//div[text()='1. Two Sum']")
    );

    firstProblem.click();

    Thread.sleep(3000); // wait for navigation

    // Step 3: Verify URL contains "two-sum"
    String currentUrl = driver.getCurrentUrl();

    if (currentUrl.contains("two-sum")) {
        System.out.println("TestCase03 Passed - URL contains 'two-sum'");
    } else {
        System.out.println("TestCase03 Failed - URL does not contain 'two-sum'");
    }

    System.out.println("End Test case: testCase03");
}
public void testCase04() {

    System.out.println("Start Test case: testCase04");

    driver.get("https://leetcode.com/problems/two-sum/");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    // ✅ Step 1: Wait for problem title (ensures full page load)
    wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//a[text()='1. Two Sum']")
    ));

    // ✅ Step 2: Now click Submissions tab
    WebElement submissionsTab = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'Submissions')][2]")
            )
    );

    submissionsTab.click();

    // ✅ Step 3: Wait until submissions page loads
    wait.until(ExpectedConditions.urlContains("submissions"));

    // ✅ Step 4: Validate login text
    if (driver.getPageSource().contains("Register") &&
        driver.getPageSource().contains("Log in")) {

        System.out.println("Register or Login text is displayed - Test Passed");
    } else {
        System.out.println("Test Failed");
    }

    System.out.println("End Test case: testCase04");
}


}
