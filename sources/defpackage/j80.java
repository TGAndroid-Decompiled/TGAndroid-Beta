package defpackage;
public final class j80 implements xv7 {
    public static final j80 a = new Object();
    public static final ld4 b = new ld4("currentCacheSizeBytes", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("maxCacheSizeBytes", a10.n(a10.m(x19.class, new jy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        xab xabVar = (xab) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, xabVar.a);
        yv7Var.g(c, xabVar.b);
    }
}
