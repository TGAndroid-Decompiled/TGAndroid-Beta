package defpackage;
public final class m9e extends Throwable {
    public final byte a;

    public m9e(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
