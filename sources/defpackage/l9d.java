package defpackage;
public class l9d extends Exception {
    public final int a;

    public l9d(int i, String str) {
        super(str);
        this.a = i;
    }

    public l9d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
