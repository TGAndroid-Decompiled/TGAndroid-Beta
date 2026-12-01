package defpackage;
public final class v70 implements hv7 {
    public static final v70 a = new Object();
    public static final pc4 b = new pc4("currentCacheSizeBytes", m00.n(m00.m(g19.class, new ux(1))));
    public static final pc4 c = new pc4("maxCacheSizeBytes", m00.n(m00.m(g19.class, new ux(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        eab eabVar = (eab) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, eabVar.a);
        iv7Var.g(c, eabVar.b);
    }
}
