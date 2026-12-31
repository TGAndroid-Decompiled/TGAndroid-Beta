package defpackage;
public final class j2 extends Throwable {
    public final byte a;

    public j2(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
