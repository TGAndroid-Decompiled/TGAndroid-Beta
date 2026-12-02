package defpackage;
public final class a80 implements xv7 {
    public static final a80 a = new Object();
    public static final ld4 b = new ld4("window", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("logSourceMetrics", z00.n(z00.m(x19.class, new iy(2))));
    public static final ld4 d = new ld4("globalMetrics", z00.n(z00.m(x19.class, new iy(3))));
    public static final ld4 e = new ld4("appNamespace", z00.n(z00.m(x19.class, new iy(4))));

    @Override
    public final void a(Object obj, Object obj2) {
        xk2 xk2Var = (xk2) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, xk2Var.a);
        yv7Var.a(c, xk2Var.b);
        yv7Var.a(d, xk2Var.c);
        yv7Var.a(e, xk2Var.d);
    }
}
