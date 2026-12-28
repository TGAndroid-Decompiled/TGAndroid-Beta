package defpackage;
public final class m80 implements mz7 {
    public static final m80 a = new Object();
    public static final kf4 b = kf4.c("batteryLevel");
    public static final kf4 c = kf4.c("batteryVelocity");
    public static final kf4 d = kf4.c("proximityOn");
    public static final kf4 e = kf4.c("orientation");
    public static final kf4 f = kf4.c("ramUsed");
    public static final kf4 g = kf4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        o13 o13Var = (o13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((hb0) o13Var).a);
        hb0 hb0Var = (hb0) o13Var;
        nz7Var.e(c, hb0Var.b);
        nz7Var.d(d, hb0Var.c);
        nz7Var.e(e, hb0Var.d);
        nz7Var.g(f, hb0Var.e);
        nz7Var.g(g, hb0Var.f);
    }
}
