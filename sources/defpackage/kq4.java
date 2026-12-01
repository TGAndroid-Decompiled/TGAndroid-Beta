package defpackage;
public final class kq4 extends t99 {
    public static final kq4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(t99.b);
    }

    public static kq4 a() {
        if (t99.a) {
            return new Exception();
        }
        return c;
    }
}
