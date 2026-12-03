package defpackage;
public final class tud extends Throwable {
    public final byte a;

    public tud(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
