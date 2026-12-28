package defpackage;
public class kwf extends Exception {
    public final int a;

    public kwf(int i, String str) {
        super(str);
        this.a = i;
    }

    public kwf(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
