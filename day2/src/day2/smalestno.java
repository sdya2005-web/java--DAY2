package day2;

import java.util.Scanner;

public class smalestno {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=ad.nextInt();
		int small=9;
		while(a>0)
		{
			int num=a%10;
			if(num>small)
			{
				small=num;
		     }
		a=a/10;
		}
	System.out.println("largest digit = "+small);
	
}
}


