package defpackage;
public final class k60 implements cu7 {
    public static final k60 a = new Object();
    public static final ub4 b = ub4.c("batteryLevel");
    public static final ub4 c = ub4.c("batteryVelocity");
    public static final ub4 d = ub4.c("proximityOn");
    public static final ub4 e = ub4.c("orientation");
    public static final ub4 f = ub4.c("ramUsed");
    public static final ub4 g = ub4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        d03 d03Var = (d03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((f90) d03Var).a);
        f90 f90Var = (f90) d03Var;
        du7Var.e(c, f90Var.b);
        du7Var.d(d, f90Var.c);
        du7Var.e(e, f90Var.d);
        du7Var.g(f, f90Var.e);
        du7Var.g(g, f90Var.f);
    }
}
