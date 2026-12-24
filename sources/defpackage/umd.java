package defpackage;
public class umd extends Exception {
    public final int a;

    public umd(int i, String str) {
        super(str);
        this.a = i;
    }

    public umd(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
