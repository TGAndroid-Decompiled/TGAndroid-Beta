package defpackage;
public final class tr4 extends xc9 {
    public static final tr4 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(xc9.b);
    }

    public static tr4 a() {
        if (xc9.a) {
            return new Exception();
        }
        return c;
    }
}
