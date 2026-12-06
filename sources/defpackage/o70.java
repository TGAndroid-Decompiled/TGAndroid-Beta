package defpackage;
public final class o70 implements nx7 {
    public static final o70 a = new Object();
    public static final yd4 b = yd4.c("timestamp");
    public static final yd4 c = yd4.c("type");
    public static final yd4 d = yd4.c("app");
    public static final yd4 e = yd4.c("device");
    public static final yd4 f = yd4.c("log");
    public static final yd4 g = yd4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, ((w90) z13Var).a);
        w90 w90Var = (w90) z13Var;
        ox7Var.a(c, w90Var.b);
        ox7Var.a(d, w90Var.c);
        ox7Var.a(e, w90Var.d);
        ox7Var.a(f, w90Var.e);
        ox7Var.a(g, w90Var.f);
    }
}
