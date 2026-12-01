package defpackage;
public final class utd extends Throwable {
    public final byte a;

    public utd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
