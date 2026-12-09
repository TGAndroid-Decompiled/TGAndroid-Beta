package defpackage;
public final class m70 implements sy7 {
    public static final m70 a = new Object();
    public static final ce4 b = ce4.c("threads");
    public static final ce4 c = ce4.c("exception");
    public static final ce4 d = ce4.c("appExitInfo");
    public static final ce4 e = ce4.c("profilingManagerInfo");
    public static final ce4 f = ce4.c("signal");
    public static final ce4 g = ce4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        w13 w13Var = (w13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((ea0) w13Var).a);
        ea0 ea0Var = (ea0) w13Var;
        ty7Var.a(c, ea0Var.b);
        ty7Var.a(d, ea0Var.c);
        ty7Var.a(e, ea0Var.d);
        ty7Var.a(f, ea0Var.e);
        ty7Var.a(g, ea0Var.f);
    }
}
