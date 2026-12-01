package defpackage;
public final class o60 implements hv7 {
    public static final o60 a = new Object();
    public static final pc4 b = pc4.c("threads");
    public static final pc4 c = pc4.c("exception");
    public static final pc4 d = pc4.c("appExitInfo");
    public static final pc4 e = pc4.c("profilingManagerInfo");
    public static final pc4 f = pc4.c("signal");
    public static final pc4 g = pc4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        t03 t03Var = (t03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((g90) t03Var).a);
        g90 g90Var = (g90) t03Var;
        iv7Var.a(c, g90Var.b);
        iv7Var.a(d, g90Var.c);
        iv7Var.a(e, g90Var.d);
        iv7Var.a(f, g90Var.e);
        iv7Var.a(g, g90Var.f);
    }
}
