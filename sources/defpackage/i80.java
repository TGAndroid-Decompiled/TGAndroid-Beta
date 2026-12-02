package defpackage;
public final class i80 implements xv7 {
    public static final i80 a = new Object();
    public static final ld4 b = new ld4("currentCacheSizeBytes", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("maxCacheSizeBytes", z00.n(z00.m(x19.class, new iy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        xab xabVar = (xab) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, xabVar.a);
        yv7Var.g(c, xabVar.b);
    }
}
