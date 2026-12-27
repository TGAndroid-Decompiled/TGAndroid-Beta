package defpackage;
public final class c90 implements t68 {
    public static final c90 a = new Object();
    public static final cj4 b = cj4.c("batteryLevel");
    public static final cj4 c = cj4.c("batteryVelocity");
    public static final cj4 d = cj4.c("proximityOn");
    public static final cj4 e = cj4.c("orientation");
    public static final cj4 f = cj4.c("ramUsed");
    public static final cj4 g = cj4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        j43 j43Var = (j43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((xb0) j43Var).a);
        xb0 xb0Var = (xb0) j43Var;
        u68Var.e(c, xb0Var.b);
        u68Var.d(d, xb0Var.c);
        u68Var.e(e, xb0Var.d);
        u68Var.g(f, xb0Var.e);
        u68Var.g(g, xb0Var.f);
    }
}
