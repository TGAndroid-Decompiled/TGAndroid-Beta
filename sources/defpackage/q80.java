package defpackage;
public final class q80 implements m08 {
    public static final q80 a = new Object();
    public static final pe4 b = new pe4("projectNumber", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 c = new pe4("messageId", o40.o(o40.n(p79.class, new ty(2))));
    public static final pe4 d = new pe4("instanceId", o40.o(o40.n(p79.class, new ty(3))));
    public static final pe4 e = new pe4("messageType", o40.o(o40.n(p79.class, new ty(4))));
    public static final pe4 f = new pe4("sdkPlatform", o40.o(o40.n(p79.class, new ty(5))));
    public static final pe4 g = new pe4("packageName", o40.o(o40.n(p79.class, new ty(6))));
    public static final pe4 h = new pe4("collapseKey", o40.o(o40.n(p79.class, new ty(7))));
    public static final pe4 i = new pe4("priority", o40.o(o40.n(p79.class, new ty(8))));
    public static final pe4 j = new pe4("ttl", o40.o(o40.n(p79.class, new ty(9))));
    public static final pe4 k = new pe4("topic", o40.o(o40.n(p79.class, new ty(10))));
    public static final pe4 l = new pe4("bulkId", o40.o(o40.n(p79.class, new ty(11))));
    public static final pe4 m = new pe4("event", o40.o(o40.n(p79.class, new ty(12))));
    public static final pe4 n = new pe4("analyticsLabel", o40.o(o40.n(p79.class, new ty(13))));
    public static final pe4 o = new pe4("campaignId", o40.o(o40.n(p79.class, new ty(14))));
    public static final pe4 p = new pe4("composerLabel", o40.o(o40.n(p79.class, new ty(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        in7 in7Var = (in7) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, in7Var.a);
        n08Var.a(c, in7Var.b);
        n08Var.a(d, in7Var.c);
        n08Var.a(e, in7Var.d);
        n08Var.a(f, hn7.ANDROID);
        n08Var.a(g, in7Var.e);
        n08Var.a(h, in7Var.f);
        n08Var.e(i, in7Var.g);
        n08Var.e(j, in7Var.h);
        n08Var.a(k, in7Var.i);
        n08Var.g(l, 0L);
        n08Var.a(m, fn7.MESSAGE_DELIVERED);
        n08Var.a(n, in7Var.j);
        n08Var.g(o, 0L);
        n08Var.a(p, in7Var.k);
    }
}
