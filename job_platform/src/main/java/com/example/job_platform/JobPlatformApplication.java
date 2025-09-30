package com.example.job_platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableEurekaServer
@EnableDiscoveryClient
@SpringBootApplication
@EntityScan(basePackages = "com.example.job_platform.Entity")
@ComponentScan(basePackages = "com.example.job_platform")
@EnableJpaRepositories(basePackages = "com.example.job_platform.Repository")
public class JobPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobPlatformApplication.class, args);
	}

}
