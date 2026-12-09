package defpackage;
public final class hxd extends Throwable {
    public final byte a;

    public hxd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
