package defpackage;
public final class h80 implements et7 {
    public static final h80 a = new Object();
    public static final vb4 b = new vb4("projectNumber", b10.n(b10.m(cz8.class, new wy(1))));
    public static final vb4 c = new vb4("messageId", b10.n(b10.m(cz8.class, new wy(2))));
    public static final vb4 d = new vb4("instanceId", b10.n(b10.m(cz8.class, new wy(3))));
    public static final vb4 e = new vb4("messageType", b10.n(b10.m(cz8.class, new wy(4))));
    public static final vb4 f = new vb4("sdkPlatform", b10.n(b10.m(cz8.class, new wy(5))));
    public static final vb4 g = new vb4("packageName", b10.n(b10.m(cz8.class, new wy(6))));
    public static final vb4 h = new vb4("collapseKey", b10.n(b10.m(cz8.class, new wy(7))));
    public static final vb4 i = new vb4("priority", b10.n(b10.m(cz8.class, new wy(8))));
    public static final vb4 j = new vb4("ttl", b10.n(b10.m(cz8.class, new wy(9))));
    public static final vb4 k = new vb4("topic", b10.n(b10.m(cz8.class, new wy(10))));
    public static final vb4 l = new vb4("bulkId", b10.n(b10.m(cz8.class, new wy(11))));
    public static final vb4 m = new vb4("event", b10.n(b10.m(cz8.class, new wy(12))));
    public static final vb4 n = new vb4("analyticsLabel", b10.n(b10.m(cz8.class, new wy(13))));
    public static final vb4 o = new vb4("campaignId", b10.n(b10.m(cz8.class, new wy(14))));
    public static final vb4 p = new vb4("composerLabel", b10.n(b10.m(cz8.class, new wy(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        rh7 rh7Var = (rh7) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, rh7Var.a);
        ft7Var.a(c, rh7Var.b);
        ft7Var.a(d, rh7Var.c);
        ft7Var.a(e, rh7Var.d);
        ft7Var.a(f, qh7.ANDROID);
        ft7Var.a(g, rh7Var.e);
        ft7Var.a(h, rh7Var.f);
        ft7Var.e(i, rh7Var.g);
        ft7Var.e(j, rh7Var.h);
        ft7Var.a(k, rh7Var.i);
        ft7Var.g(l, 0L);
        ft7Var.a(m, oh7.MESSAGE_DELIVERED);
        ft7Var.a(n, rh7Var.j);
        ft7Var.g(o, 0L);
        ft7Var.a(p, rh7Var.k);
    }
}
