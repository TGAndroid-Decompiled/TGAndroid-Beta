package defpackage;
public final class qsd extends Throwable {
    public final byte a;

    public qsd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
