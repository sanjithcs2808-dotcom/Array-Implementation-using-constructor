import java.util.*;
public class Array{
    int[] arr;
    int size,capacity;
    Array (int capacity){//CONSTRUCTOR
        arr=new int[capacity];
        this.capacity=capacity;
        size=0;
    }
    boolean insert(int index,int element){
        if(index<0 || size >= capacity || index > size){
            System.out.println("Invalid index");
            return false;
        }
        for(int i=size;i>index;i--){
            arr[i]=arr[i-1];
        }
        arr[index]=element;
        size++;
        return true;
    }
    void display(){
        for(int i=0;i<size;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    int get(int index){
        if(index<0 || index >=size){
            System.out.println("Invalid index");
            return -99999;
        }
        return arr[index];
    }
    int set(int index, int element){
        if(index<0 || index >=size){
            System.out.println("Invalid index");
            return -9999;
        }
        arr[index]=element;
        return element;
    }
    int search(int element)
    {
        for(int i=0;i<size;i++){
            if(arr[i]==element)
                return i;
        }
        return -1;
    }
    boolean delete(int index){
         if(index<0 || index >=size){
            System.out.println("Can't delete cuz index is invalid");
            return false;
        }
        
        for(int i=index;i<size;i++){
            arr[i] = arr[i+1];
        }
        size--;
        return true;
    }
    public static void main(String[] args){
        Array arr1 = new Array(5);
        arr1.insert(0,1);
        arr1.insert(1,3);
        arr1.insert(2,5);
        arr1.insert(3,7);
        arr1.insert(4,15);
    
        arr1.display();

        System.out.println("Element at 2nd index "+arr1.get(2));
        System.out.println("10 is updated at the 3rd index "+arr1.set(3, 10));

        System.out.println("Search is done and element 3 is found at the index "+arr1.search(3));

        System.out.println("Deleting 3 is done"+arr1.delete(3));

        arr1.display();
    }
}
