package defpackage;
public class ddd extends Exception {
    public final int a;

    public ddd(int i, String str) {
        super(str);
        this.a = i;
    }

    public ddd(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
