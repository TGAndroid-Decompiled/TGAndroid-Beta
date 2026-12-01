package defpackage;
public final class uq7 extends p99 {
    public static final uq7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(p99.b);
    }

    public static uq7 a() {
        if (p99.a) {
            return new Exception();
        }
        return c;
    }
}
