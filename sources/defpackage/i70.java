package defpackage;
public final class i70 implements wv7 {
    public static final i70 a = new Object();
    public static final kd4 b = kd4.c("timestamp");
    public static final kd4 c = kd4.c("type");
    public static final kd4 d = kd4.c("app");
    public static final kd4 e = kd4.c("device");
    public static final kd4 f = kd4.c("log");
    public static final kd4 g = kd4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((q90) u13Var).a);
        q90 q90Var = (q90) u13Var;
        xv7Var.a(c, q90Var.b);
        xv7Var.a(d, q90Var.c);
        xv7Var.a(e, q90Var.d);
        xv7Var.a(f, q90Var.e);
        xv7Var.a(g, q90Var.f);
    }
}
