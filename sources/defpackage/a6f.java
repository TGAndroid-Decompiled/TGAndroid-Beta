package defpackage;
public class a6f extends Exception {
    public final int a;

    public a6f(int i, String str) {
        super(str);
        this.a = i;
    }

    public a6f(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
