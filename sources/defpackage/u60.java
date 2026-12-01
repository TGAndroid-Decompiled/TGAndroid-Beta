package defpackage;
public final class u60 implements hv7 {
    public static final u60 a = new Object();
    public static final pc4 b = pc4.c("batteryLevel");
    public static final pc4 c = pc4.c("batteryVelocity");
    public static final pc4 d = pc4.c("proximityOn");
    public static final pc4 e = pc4.c("orientation");
    public static final pc4 f = pc4.c("ramUsed");
    public static final pc4 g = pc4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        w03 w03Var = (w03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((p90) w03Var).a);
        p90 p90Var = (p90) w03Var;
        iv7Var.e(c, p90Var.b);
        iv7Var.d(d, p90Var.c);
        iv7Var.e(e, p90Var.d);
        iv7Var.g(f, p90Var.e);
        iv7Var.g(g, p90Var.f);
    }
}
