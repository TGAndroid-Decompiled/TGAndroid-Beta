package defpackage;
public final class hl7 extends Exception {
    public final byte a;

    public hl7(String str, Throwable th) {
        super(str, th);
        r4f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public hl7(String str, int i) {
        super(str);
        r4f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
