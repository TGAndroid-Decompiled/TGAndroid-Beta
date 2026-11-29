package defpackage;
public final class e70 implements et7 {
    public static final e70 a = new Object();
    public static final vb4 b = vb4.c("threads");
    public static final vb4 c = vb4.c("exception");
    public static final vb4 d = vb4.c("appExitInfo");
    public static final vb4 e = vb4.c("profilingManagerInfo");
    public static final vb4 f = vb4.c("signal");
    public static final vb4 g = vb4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        v03 v03Var = (v03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((w90) v03Var).a);
        w90 w90Var = (w90) v03Var;
        ft7Var.a(c, w90Var.b);
        ft7Var.a(d, w90Var.c);
        ft7Var.a(e, w90Var.d);
        ft7Var.a(f, w90Var.e);
        ft7Var.a(g, w90Var.f);
    }
}
