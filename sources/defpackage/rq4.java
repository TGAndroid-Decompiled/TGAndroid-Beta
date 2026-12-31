package defpackage;
public final class rq4 extends u99 {
    public static final rq4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(u99.b);
    }

    public static rq4 a() {
        if (u99.a) {
            return new Exception();
        }
        return c;
    }
}
