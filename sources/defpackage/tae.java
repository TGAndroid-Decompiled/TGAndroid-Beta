package defpackage;
public final class tae extends Throwable {
    public final byte a;

    public tae(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
