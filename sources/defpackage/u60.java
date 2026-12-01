package defpackage;
public final class u60 implements gv7 {
    public static final u60 a = new Object();
    public static final qc4 b = qc4.c("batteryLevel");
    public static final qc4 c = qc4.c("batteryVelocity");
    public static final qc4 d = qc4.c("proximityOn");
    public static final qc4 e = qc4.c("orientation");
    public static final qc4 f = qc4.c("ramUsed");
    public static final qc4 g = qc4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        w03 w03Var = (w03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((p90) w03Var).a);
        p90 p90Var = (p90) w03Var;
        hv7Var.e(c, p90Var.b);
        hv7Var.d(d, p90Var.c);
        hv7Var.e(e, p90Var.d);
        hv7Var.g(f, p90Var.e);
        hv7Var.g(g, p90Var.f);
    }
}
