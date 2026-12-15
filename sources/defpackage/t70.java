package defpackage;
public final class t70 implements fz7 {
    public static final t70 a = new Object();
    public static final re4 b = re4.c("batteryLevel");
    public static final re4 c = re4.c("batteryVelocity");
    public static final re4 d = re4.c("proximityOn");
    public static final re4 e = re4.c("orientation");
    public static final re4 f = re4.c("ramUsed");
    public static final re4 g = re4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        j23 j23Var = (j23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((oa0) j23Var).a);
        oa0 oa0Var = (oa0) j23Var;
        gz7Var.e(c, oa0Var.b);
        gz7Var.d(d, oa0Var.c);
        gz7Var.e(e, oa0Var.d);
        gz7Var.g(f, oa0Var.e);
        gz7Var.g(g, oa0Var.f);
    }
}
