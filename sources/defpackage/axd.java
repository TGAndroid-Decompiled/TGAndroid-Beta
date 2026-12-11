package defpackage;
public final class axd extends Throwable {
    public final byte a;

    public axd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
