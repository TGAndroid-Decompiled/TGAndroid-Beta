package defpackage;
public final class i70 implements xv7 {
    public static final i70 a = new Object();
    public static final ld4 b = ld4.c("batteryLevel");
    public static final ld4 c = ld4.c("batteryVelocity");
    public static final ld4 d = ld4.c("proximityOn");
    public static final ld4 e = ld4.c("orientation");
    public static final ld4 f = ld4.c("ramUsed");
    public static final ld4 g = ld4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        q13 q13Var = (q13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((da0) q13Var).a);
        da0 da0Var = (da0) q13Var;
        yv7Var.e(c, da0Var.b);
        yv7Var.d(d, da0Var.c);
        yv7Var.e(e, da0Var.d);
        yv7Var.g(f, da0Var.e);
        yv7Var.g(g, da0Var.f);
    }
}
