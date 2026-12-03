package defpackage;
public final class b70 implements wv7 {
    public static final b70 a = new Object();
    public static final kd4 b = kd4.c("threads");
    public static final kd4 c = kd4.c("exception");
    public static final kd4 d = kd4.c("appExitInfo");
    public static final kd4 e = kd4.c("profilingManagerInfo");
    public static final kd4 f = kd4.c("signal");
    public static final kd4 g = kd4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((t90) m13Var).a);
        t90 t90Var = (t90) m13Var;
        xv7Var.a(c, t90Var.b);
        xv7Var.a(d, t90Var.c);
        xv7Var.a(e, t90Var.d);
        xv7Var.a(f, t90Var.e);
        xv7Var.a(g, t90Var.f);
    }
}
