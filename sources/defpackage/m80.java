package defpackage;
public final class m80 implements s08 {
    public static final m80 a = new Object();
    public static final lf4 b = lf4.c("batteryLevel");
    public static final lf4 c = lf4.c("batteryVelocity");
    public static final lf4 d = lf4.c("proximityOn");
    public static final lf4 e = lf4.c("orientation");
    public static final lf4 f = lf4.c("ramUsed");
    public static final lf4 g = lf4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((hb0) p13Var).a);
        hb0 hb0Var = (hb0) p13Var;
        t08Var.e(c, hb0Var.b);
        t08Var.d(d, hb0Var.c);
        t08Var.e(e, hb0Var.d);
        t08Var.g(f, hb0Var.e);
        t08Var.g(g, hb0Var.f);
    }
}
