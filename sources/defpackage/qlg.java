package defpackage;
public final class qlg extends Throwable {
    public final byte a;

    public qlg(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
