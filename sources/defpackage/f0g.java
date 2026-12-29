package defpackage;
public class f0g extends Exception {
    public final int a;

    public f0g(int i, String str) {
        super(str);
        this.a = i;
    }

    public f0g(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
