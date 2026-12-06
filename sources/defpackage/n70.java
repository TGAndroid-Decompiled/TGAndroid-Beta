package defpackage;
public final class n70 implements nx7 {
    public static final n70 a = new Object();
    public static final yd4 b = yd4.c("batteryLevel");
    public static final yd4 c = yd4.c("batteryVelocity");
    public static final yd4 d = yd4.c("proximityOn");
    public static final yd4 e = yd4.c("orientation");
    public static final yd4 f = yd4.c("ramUsed");
    public static final yd4 g = yd4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((ia0) u13Var).a);
        ia0 ia0Var = (ia0) u13Var;
        ox7Var.e(c, ia0Var.b);
        ox7Var.d(d, ia0Var.c);
        ox7Var.e(e, ia0Var.d);
        ox7Var.g(f, ia0Var.e);
        ox7Var.g(g, ia0Var.f);
    }
}
