package defpackage;
public final class s70 implements fy7 {
    public static final s70 a = new Object();
    public static final be4 b = be4.c("batteryLevel");
    public static final be4 c = be4.c("batteryVelocity");
    public static final be4 d = be4.c("proximityOn");
    public static final be4 e = be4.c("orientation");
    public static final be4 f = be4.c("ramUsed");
    public static final be4 g = be4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, ((na0) x13Var).a);
        na0 na0Var = (na0) x13Var;
        gy7Var.e(c, na0Var.b);
        gy7Var.d(d, na0Var.c);
        gy7Var.e(e, na0Var.d);
        gy7Var.g(f, na0Var.e);
        gy7Var.g(g, na0Var.f);
    }
}
