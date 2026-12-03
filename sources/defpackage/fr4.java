package defpackage;
public final class fr4 extends la9 {
    public static final fr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(la9.b);
    }

    public static fr4 a() {
        if (la9.a) {
            return new Exception();
        }
        return c;
    }
}
