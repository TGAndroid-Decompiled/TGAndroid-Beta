package defpackage;
public final class e90 implements y68 {
    public static final e90 a = new Object();
    public static final jj4 b = jj4.c("batteryLevel");
    public static final jj4 c = jj4.c("batteryVelocity");
    public static final jj4 d = jj4.c("proximityOn");
    public static final jj4 e = jj4.c("orientation");
    public static final jj4 f = jj4.c("ramUsed");
    public static final jj4 g = jj4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        r43 r43Var = (r43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, ((zb0) r43Var).a);
        zb0 zb0Var = (zb0) r43Var;
        z68Var.e(c, zb0Var.b);
        z68Var.d(d, zb0Var.c);
        z68Var.e(e, zb0Var.d);
        z68Var.g(f, zb0Var.e);
        z68Var.g(g, zb0Var.f);
    }
}
