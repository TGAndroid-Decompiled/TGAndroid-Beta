package defpackage;
public final class g80 implements s08 {
    public static final g80 a = new Object();
    public static final lf4 b = lf4.c("threads");
    public static final lf4 c = lf4.c("exception");
    public static final lf4 d = lf4.c("appExitInfo");
    public static final lf4 e = lf4.c("profilingManagerInfo");
    public static final lf4 f = lf4.c("signal");
    public static final lf4 g = lf4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((ya0) m13Var).a);
        ya0 ya0Var = (ya0) m13Var;
        t08Var.a(c, ya0Var.b);
        t08Var.a(d, ya0Var.c);
        t08Var.a(e, ya0Var.d);
        t08Var.a(f, ya0Var.e);
        t08Var.a(g, ya0Var.f);
    }
}
