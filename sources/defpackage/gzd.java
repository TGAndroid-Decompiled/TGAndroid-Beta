package defpackage;
public final class gzd extends Throwable {
    public final byte a;

    public gzd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
