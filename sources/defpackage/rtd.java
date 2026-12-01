package defpackage;
public final class rtd extends Throwable {
    public final byte a;

    public rtd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
