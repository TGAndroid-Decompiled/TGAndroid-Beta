package defpackage;
public final class q2e extends Throwable {
    public final byte a;

    public q2e(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
