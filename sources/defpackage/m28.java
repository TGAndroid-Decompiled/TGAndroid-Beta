package defpackage;
public final class m28 extends om9 {
    public static final m28 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(om9.b);
    }

    public static m28 a() {
        if (om9.a) {
            return new Exception();
        }
        return c;
    }
}
