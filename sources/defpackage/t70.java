package defpackage;
public final class t70 implements cz7 {
    public static final t70 a = new Object();
    public static final pe4 b = pe4.c("batteryLevel");
    public static final pe4 c = pe4.c("batteryVelocity");
    public static final pe4 d = pe4.c("proximityOn");
    public static final pe4 e = pe4.c("orientation");
    public static final pe4 f = pe4.c("ramUsed");
    public static final pe4 g = pe4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        j23 j23Var = (j23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((oa0) j23Var).a);
        oa0 oa0Var = (oa0) j23Var;
        dz7Var.e(c, oa0Var.b);
        dz7Var.d(d, oa0Var.c);
        dz7Var.e(e, oa0Var.d);
        dz7Var.g(f, oa0Var.e);
        dz7Var.g(g, oa0Var.f);
    }
}
