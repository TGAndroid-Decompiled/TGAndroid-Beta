package defpackage;
public final class an7 extends Exception {
    public final byte a;

    public an7(String str, Throwable th) {
        super(str, th);
        j7f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public an7(String str, int i) {
        super(str);
        j7f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
