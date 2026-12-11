package defpackage;
public final class bu7 extends xc9 {
    public static final bu7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(xc9.b);
    }

    public static bu7 a() {
        if (xc9.a) {
            return new Exception();
        }
        return c;
    }
}
