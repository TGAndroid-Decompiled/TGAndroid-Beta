package defpackage;
public final class krd extends Throwable {
    public final byte a;

    public krd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
