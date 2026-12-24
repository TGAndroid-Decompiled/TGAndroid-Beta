package defpackage;
public final class gw7 extends ag9 {
    public static final gw7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(ag9.b);
    }

    public static gw7 a() {
        if (ag9.a) {
            return new Exception();
        }
        return c;
    }
}
