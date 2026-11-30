package defpackage;
public final class vi7 extends Exception {
    public final byte a;

    public vi7(String str, Throwable th) {
        super(str, th);
        r0f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public vi7(String str, int i) {
        super(str);
        r0f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
