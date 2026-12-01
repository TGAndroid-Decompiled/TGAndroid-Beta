package defpackage;
public final class vtd extends Throwable {
    public final byte a;

    public vtd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
