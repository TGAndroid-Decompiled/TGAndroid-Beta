package defpackage;
public final class e90 implements k68 {
    public static final e90 a = new Object();
    public static final hj4 b = hj4.c("batteryLevel");
    public static final hj4 c = hj4.c("batteryVelocity");
    public static final hj4 d = hj4.c("proximityOn");
    public static final hj4 e = hj4.c("orientation");
    public static final hj4 f = hj4.c("ramUsed");
    public static final hj4 g = hj4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        p43 p43Var = (p43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ((zb0) p43Var).a);
        zb0 zb0Var = (zb0) p43Var;
        l68Var.e(c, zb0Var.b);
        l68Var.d(d, zb0Var.c);
        l68Var.e(e, zb0Var.d);
        l68Var.g(f, zb0Var.e);
        l68Var.g(g, zb0Var.f);
    }
}
