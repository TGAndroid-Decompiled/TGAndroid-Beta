package defpackage;
public final class vj7 extends Exception {
    public final byte a;

    public vj7(String str, Throwable th) {
        super(str, th);
        t1f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public vj7(String str, int i) {
        super(str);
        t1f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
