package defpackage;
public final class czd extends Throwable {
    public final byte a;

    public czd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
