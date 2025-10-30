package Testjenkins;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest {

    @Test
    public void verifyGoogleTitle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("Page Title is: " + title);

        Assert.assertTrue(title.contains("Google"), "Title does not match");
        driver.quit();
    }
}
