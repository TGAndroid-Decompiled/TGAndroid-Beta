package defpackage;
public class fkd extends Exception {
    public final int a;

    public fkd(int i, String str) {
        super(str);
        this.a = i;
    }

    public fkd(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
