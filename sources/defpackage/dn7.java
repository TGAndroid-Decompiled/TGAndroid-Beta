package defpackage;
public final class dn7 extends Exception {
    public final byte a;

    public dn7(String str, Throwable th) {
        super(str, th);
        n7f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public dn7(String str, int i) {
        super(str);
        n7f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
