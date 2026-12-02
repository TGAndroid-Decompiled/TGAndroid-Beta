package defpackage;
public final class uud extends Throwable {
    public final byte a;

    public uud(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
