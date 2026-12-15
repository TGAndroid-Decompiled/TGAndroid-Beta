package defpackage;
public final class syd extends Throwable {
    public final byte a;

    public syd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
