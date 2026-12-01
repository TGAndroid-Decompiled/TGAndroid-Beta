package defpackage;
public final class v70 implements dv7 {
    public static final v70 a = new Object();
    public static final pc4 b = new pc4("currentCacheSizeBytes", m00.n(m00.m(c19.class, new ux(1))));
    public static final pc4 c = new pc4("maxCacheSizeBytes", m00.n(m00.m(c19.class, new ux(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        aab aabVar = (aab) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, aabVar.a);
        ev7Var.g(c, aabVar.b);
    }
}
