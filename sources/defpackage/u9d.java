package defpackage;
public class u9d extends Exception {
    public final int a;

    public u9d(int i, String str) {
        super(str);
        this.a = i;
    }

    public u9d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
