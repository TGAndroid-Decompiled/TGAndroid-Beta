package defpackage;
public final class bce extends Throwable {
    public final byte a;

    public bce(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
