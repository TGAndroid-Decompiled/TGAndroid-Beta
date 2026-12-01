package defpackage;
public final class u60 implements dv7 {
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
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((p90) w03Var).a);
        p90 p90Var = (p90) w03Var;
        ev7Var.e(c, p90Var.b);
        ev7Var.d(d, p90Var.c);
        ev7Var.e(e, p90Var.d);
        ev7Var.g(f, p90Var.e);
        ev7Var.g(g, p90Var.f);
    }
}
