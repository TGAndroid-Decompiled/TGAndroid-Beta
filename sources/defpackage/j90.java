package defpackage;
public final class j90 implements mz7 {
    public static final j90 a = new Object();
    public static final kf4 b = new kf4("projectNumber", h50.o(h50.n(e59.class, new hz(1))));
    public static final kf4 c = new kf4("messageId", h50.o(h50.n(e59.class, new hz(2))));
    public static final kf4 d = new kf4("instanceId", h50.o(h50.n(e59.class, new hz(3))));
    public static final kf4 e = new kf4("messageType", h50.o(h50.n(e59.class, new hz(4))));
    public static final kf4 f = new kf4("sdkPlatform", h50.o(h50.n(e59.class, new hz(5))));
    public static final kf4 g = new kf4("packageName", h50.o(h50.n(e59.class, new hz(6))));
    public static final kf4 h = new kf4("collapseKey", h50.o(h50.n(e59.class, new hz(7))));
    public static final kf4 i = new kf4("priority", h50.o(h50.n(e59.class, new hz(8))));
    public static final kf4 j = new kf4("ttl", h50.o(h50.n(e59.class, new hz(9))));
    public static final kf4 k = new kf4("topic", h50.o(h50.n(e59.class, new hz(10))));
    public static final kf4 l = new kf4("bulkId", h50.o(h50.n(e59.class, new hz(11))));
    public static final kf4 m = new kf4("event", h50.o(h50.n(e59.class, new hz(12))));
    public static final kf4 n = new kf4("analyticsLabel", h50.o(h50.n(e59.class, new hz(13))));
    public static final kf4 o = new kf4("campaignId", h50.o(h50.n(e59.class, new hz(14))));
    public static final kf4 p = new kf4("composerLabel", h50.o(h50.n(e59.class, new hz(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        cm7 cm7Var = (cm7) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, cm7Var.a);
        nz7Var.a(c, cm7Var.b);
        nz7Var.a(d, cm7Var.c);
        nz7Var.a(e, cm7Var.d);
        nz7Var.a(f, bm7.ANDROID);
        nz7Var.a(g, cm7Var.e);
        nz7Var.a(h, cm7Var.f);
        nz7Var.e(i, cm7Var.g);
        nz7Var.e(j, cm7Var.h);
        nz7Var.a(k, cm7Var.i);
        nz7Var.g(l, 0L);
        nz7Var.a(m, zl7.MESSAGE_DELIVERED);
        nz7Var.a(n, cm7Var.j);
        nz7Var.g(o, 0L);
        nz7Var.a(p, cm7Var.k);
    }
}
