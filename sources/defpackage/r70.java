package defpackage;
public final class r70 implements dv7 {
    public static final r70 a = new Object();
    public static final pc4 b = new pc4("projectNumber", m00.n(m00.m(c19.class, new ux(1))));
    public static final pc4 c = new pc4("messageId", m00.n(m00.m(c19.class, new ux(2))));
    public static final pc4 d = new pc4("instanceId", m00.n(m00.m(c19.class, new ux(3))));
    public static final pc4 e = new pc4("messageType", m00.n(m00.m(c19.class, new ux(4))));
    public static final pc4 f = new pc4("sdkPlatform", m00.n(m00.m(c19.class, new ux(5))));
    public static final pc4 g = new pc4("packageName", m00.n(m00.m(c19.class, new ux(6))));
    public static final pc4 h = new pc4("collapseKey", m00.n(m00.m(c19.class, new ux(7))));
    public static final pc4 i = new pc4("priority", m00.n(m00.m(c19.class, new ux(8))));
    public static final pc4 j = new pc4("ttl", m00.n(m00.m(c19.class, new ux(9))));
    public static final pc4 k = new pc4("topic", m00.n(m00.m(c19.class, new ux(10))));
    public static final pc4 l = new pc4("bulkId", m00.n(m00.m(c19.class, new ux(11))));
    public static final pc4 m = new pc4("event", m00.n(m00.m(c19.class, new ux(12))));
    public static final pc4 n = new pc4("analyticsLabel", m00.n(m00.m(c19.class, new ux(13))));
    public static final pc4 o = new pc4("campaignId", m00.n(m00.m(c19.class, new ux(14))));
    public static final pc4 p = new pc4("composerLabel", m00.n(m00.m(c19.class, new ux(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        yi7 yi7Var = (yi7) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, yi7Var.a);
        ev7Var.a(c, yi7Var.b);
        ev7Var.a(d, yi7Var.c);
        ev7Var.a(e, yi7Var.d);
        ev7Var.a(f, xi7.ANDROID);
        ev7Var.a(g, yi7Var.e);
        ev7Var.a(h, yi7Var.f);
        ev7Var.e(i, yi7Var.g);
        ev7Var.e(j, yi7Var.h);
        ev7Var.a(k, yi7Var.i);
        ev7Var.g(l, 0L);
        ev7Var.a(m, vi7.MESSAGE_DELIVERED);
        ev7Var.a(n, yi7Var.j);
        ev7Var.g(o, 0L);
        ev7Var.a(p, yi7Var.k);
    }
}
