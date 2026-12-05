package defpackage;
public final class jwd extends Throwable {
    public final byte a;

    public jwd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
