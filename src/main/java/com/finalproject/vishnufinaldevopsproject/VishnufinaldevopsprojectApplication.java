package com.finalproject.vishnufinaldevopsproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@SpringBootApplication
public class VishnufinaldevopsprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(VishnufinaldevopsprojectApplication.class, args);
	}
		@GetMapping("/welcome")
	    public String welcome() {
	        return "Welcome to TechNimbus DevOps Project by Vishnuvarthini!";
	    }

	    @GetMapping("/about")
	    public String about() {
	        return "This TechNimbus DevOps Project application is a part of a CI/CD DevOps automation with Integration of Jenkins and Docker.";
	    }

	    @GetMapping("/home")
	    public String home() {
	        return " TechNimbus DevOps Project Home Page - DevOps Automation Successful!";
	    
	}

}
