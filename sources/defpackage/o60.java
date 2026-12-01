package defpackage;
public final class o60 implements gv7 {
    public static final o60 a = new Object();
    public static final qc4 b = qc4.c("threads");
    public static final qc4 c = qc4.c("exception");
    public static final qc4 d = qc4.c("appExitInfo");
    public static final qc4 e = qc4.c("profilingManagerInfo");
    public static final qc4 f = qc4.c("signal");
    public static final qc4 g = qc4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        t03 t03Var = (t03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((g90) t03Var).a);
        g90 g90Var = (g90) t03Var;
        hv7Var.a(c, g90Var.b);
        hv7Var.a(d, g90Var.c);
        hv7Var.a(e, g90Var.d);
        hv7Var.a(f, g90Var.e);
        hv7Var.a(g, g90Var.f);
    }
}
