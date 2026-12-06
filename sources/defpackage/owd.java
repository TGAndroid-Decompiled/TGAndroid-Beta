package defpackage;
public final class owd extends Throwable {
    public final byte a;

    public owd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
