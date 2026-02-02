package testcase;

import org.testng.annotations.Test;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import browser.Browser;
import pages.Cartpage;
import pages.Filterpage;
import pages.Searchpage;
import pages.loginpage;
import listeners.TestListener;

@Listeners(listeners.TestListener.class)
public class test1 {

    @Test
    public void init() throws InterruptedException {

        TestListener.logStep("Opening Browser and navigating to Amazon");
        Browser.openBrowser();
        Browser.navigate("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
        
        TestListener.logStep("Navigating to Login Page Link");
        loginpage.link();

        TestListener.logStep("Entering product name in Search Bar");
        Searchpage.searchbar();
        
        TestListener.logStep("Applying Category Filters");
        Filterpage.filter();
        
        TestListener.logStep("Adding item to Cart");
        Cartpage.cartadd();
        
        TestListener.logStep("Verifying Cart Price");
        Cartpage.cartprice();
        
//        TestListener.logStep("All page tasks completed successfully.");
//        Browser.closeBrowser();
    }
}





