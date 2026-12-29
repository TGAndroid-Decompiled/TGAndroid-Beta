package defpackage;
public final class j90 implements s08 {
    public static final j90 a = new Object();
    public static final lf4 b = new lf4("projectNumber", h50.o(h50.n(w69.class, new hz(1))));
    public static final lf4 c = new lf4("messageId", h50.o(h50.n(w69.class, new hz(2))));
    public static final lf4 d = new lf4("instanceId", h50.o(h50.n(w69.class, new hz(3))));
    public static final lf4 e = new lf4("messageType", h50.o(h50.n(w69.class, new hz(4))));
    public static final lf4 f = new lf4("sdkPlatform", h50.o(h50.n(w69.class, new hz(5))));
    public static final lf4 g = new lf4("packageName", h50.o(h50.n(w69.class, new hz(6))));
    public static final lf4 h = new lf4("collapseKey", h50.o(h50.n(w69.class, new hz(7))));
    public static final lf4 i = new lf4("priority", h50.o(h50.n(w69.class, new hz(8))));
    public static final lf4 j = new lf4("ttl", h50.o(h50.n(w69.class, new hz(9))));
    public static final lf4 k = new lf4("topic", h50.o(h50.n(w69.class, new hz(10))));
    public static final lf4 l = new lf4("bulkId", h50.o(h50.n(w69.class, new hz(11))));
    public static final lf4 m = new lf4("event", h50.o(h50.n(w69.class, new hz(12))));
    public static final lf4 n = new lf4("analyticsLabel", h50.o(h50.n(w69.class, new hz(13))));
    public static final lf4 o = new lf4("campaignId", h50.o(h50.n(w69.class, new hz(14))));
    public static final lf4 p = new lf4("composerLabel", h50.o(h50.n(w69.class, new hz(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        hn7 hn7Var = (hn7) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, hn7Var.a);
        t08Var.a(c, hn7Var.b);
        t08Var.a(d, hn7Var.c);
        t08Var.a(e, hn7Var.d);
        t08Var.a(f, gn7.ANDROID);
        t08Var.a(g, hn7Var.e);
        t08Var.a(h, hn7Var.f);
        t08Var.e(i, hn7Var.g);
        t08Var.e(j, hn7Var.h);
        t08Var.a(k, hn7Var.i);
        t08Var.g(l, 0L);
        t08Var.a(m, en7.MESSAGE_DELIVERED);
        t08Var.a(n, hn7Var.j);
        t08Var.g(o, 0L);
        t08Var.a(p, hn7Var.k);
    }
}
