package defpackage;
public class mld extends Exception {
    public final int a;

    public mld(int i, String str) {
        super(str);
        this.a = i;
    }

    public mld(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
