package defpackage;
public final class c70 implements xv7 {
    public static final c70 a = new Object();
    public static final ld4 b = ld4.c("threads");
    public static final ld4 c = ld4.c("exception");
    public static final ld4 d = ld4.c("appExitInfo");
    public static final ld4 e = ld4.c("profilingManagerInfo");
    public static final ld4 f = ld4.c("signal");
    public static final ld4 g = ld4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((u90) n13Var).a);
        u90 u90Var = (u90) n13Var;
        yv7Var.a(c, u90Var.b);
        yv7Var.a(d, u90Var.c);
        yv7Var.a(e, u90Var.d);
        yv7Var.a(f, u90Var.e);
        yv7Var.a(g, u90Var.f);
    }
}
