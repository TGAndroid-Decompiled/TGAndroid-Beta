package defpackage;
public final class e80 implements xv7 {
    public static final e80 a = new Object();
    public static final ld4 b = new ld4("logSource", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("logEventDropped", a10.n(a10.m(x19.class, new jy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        hi6 hi6Var = (hi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, hi6Var.a);
        yv7Var.a(c, hi6Var.b);
    }
}
