package defpackage;
public final class i70 implements gx7 {
    public static final i70 a = new Object();
    public static final ud4 b = ud4.c("batteryLevel");
    public static final ud4 c = ud4.c("batteryVelocity");
    public static final ud4 d = ud4.c("proximityOn");
    public static final ud4 e = ud4.c("orientation");
    public static final ud4 f = ud4.c("ramUsed");
    public static final ud4 g = ud4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((da0) p13Var).a);
        da0 da0Var = (da0) p13Var;
        hx7Var.e(c, da0Var.b);
        hx7Var.d(d, da0Var.c);
        hx7Var.e(e, da0Var.d);
        hx7Var.g(f, da0Var.e);
        hx7Var.g(g, da0Var.f);
    }
}
