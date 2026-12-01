package defpackage;
public final class r70 implements hv7 {
    public static final r70 a = new Object();
    public static final pc4 b = new pc4("projectNumber", m00.n(m00.m(g19.class, new ux(1))));
    public static final pc4 c = new pc4("messageId", m00.n(m00.m(g19.class, new ux(2))));
    public static final pc4 d = new pc4("instanceId", m00.n(m00.m(g19.class, new ux(3))));
    public static final pc4 e = new pc4("messageType", m00.n(m00.m(g19.class, new ux(4))));
    public static final pc4 f = new pc4("sdkPlatform", m00.n(m00.m(g19.class, new ux(5))));
    public static final pc4 g = new pc4("packageName", m00.n(m00.m(g19.class, new ux(6))));
    public static final pc4 h = new pc4("collapseKey", m00.n(m00.m(g19.class, new ux(7))));
    public static final pc4 i = new pc4("priority", m00.n(m00.m(g19.class, new ux(8))));
    public static final pc4 j = new pc4("ttl", m00.n(m00.m(g19.class, new ux(9))));
    public static final pc4 k = new pc4("topic", m00.n(m00.m(g19.class, new ux(10))));
    public static final pc4 l = new pc4("bulkId", m00.n(m00.m(g19.class, new ux(11))));
    public static final pc4 m = new pc4("event", m00.n(m00.m(g19.class, new ux(12))));
    public static final pc4 n = new pc4("analyticsLabel", m00.n(m00.m(g19.class, new ux(13))));
    public static final pc4 o = new pc4("campaignId", m00.n(m00.m(g19.class, new ux(14))));
    public static final pc4 p = new pc4("composerLabel", m00.n(m00.m(g19.class, new ux(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        zi7 zi7Var = (zi7) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, zi7Var.a);
        iv7Var.a(c, zi7Var.b);
        iv7Var.a(d, zi7Var.c);
        iv7Var.a(e, zi7Var.d);
        iv7Var.a(f, yi7.ANDROID);
        iv7Var.a(g, zi7Var.e);
        iv7Var.a(h, zi7Var.f);
        iv7Var.e(i, zi7Var.g);
        iv7Var.e(j, zi7Var.h);
        iv7Var.a(k, zi7Var.i);
        iv7Var.g(l, 0L);
        iv7Var.a(m, wi7.MESSAGE_DELIVERED);
        iv7Var.a(n, zi7Var.j);
        iv7Var.g(o, 0L);
        iv7Var.a(p, zi7Var.k);
    }
}
