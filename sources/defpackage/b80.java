package defpackage;
public final class b80 implements xv7 {
    public static final b80 a = new Object();
    public static final ld4 b = new ld4("window", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("logSourceMetrics", a10.n(a10.m(x19.class, new jy(2))));
    public static final ld4 d = new ld4("globalMetrics", a10.n(a10.m(x19.class, new jy(3))));
    public static final ld4 e = new ld4("appNamespace", a10.n(a10.m(x19.class, new jy(4))));

    @Override
    public final void a(Object obj, Object obj2) {
        yk2 yk2Var = (yk2) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, yk2Var.a);
        yv7Var.a(c, yk2Var.b);
        yv7Var.a(d, yk2Var.c);
        yv7Var.a(e, yk2Var.d);
    }
}
