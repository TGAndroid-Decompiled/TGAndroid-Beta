package defpackage;
public abstract class pvd {
    public static final bb4 a;
    public static final bb4[] b;

    static {
        bb4 bb4Var = new bb4("register", -1, 1L, true);
        a = bb4Var;
        b = new bb4[]{bb4Var, new bb4("unregister", -1, 1L, true)};
    }
}
