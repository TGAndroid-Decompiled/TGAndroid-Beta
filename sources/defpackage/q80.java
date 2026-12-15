package defpackage;
public final class q80 implements iz7 {
    public static final q80 a = new Object();
    public static final se4 b = new se4("projectNumber", o40.o(o40.n(v59.class, new ty(1))));
    public static final se4 c = new se4("messageId", o40.o(o40.n(v59.class, new ty(2))));
    public static final se4 d = new se4("instanceId", o40.o(o40.n(v59.class, new ty(3))));
    public static final se4 e = new se4("messageType", o40.o(o40.n(v59.class, new ty(4))));
    public static final se4 f = new se4("sdkPlatform", o40.o(o40.n(v59.class, new ty(5))));
    public static final se4 g = new se4("packageName", o40.o(o40.n(v59.class, new ty(6))));
    public static final se4 h = new se4("collapseKey", o40.o(o40.n(v59.class, new ty(7))));
    public static final se4 i = new se4("priority", o40.o(o40.n(v59.class, new ty(8))));
    public static final se4 j = new se4("ttl", o40.o(o40.n(v59.class, new ty(9))));
    public static final se4 k = new se4("topic", o40.o(o40.n(v59.class, new ty(10))));
    public static final se4 l = new se4("bulkId", o40.o(o40.n(v59.class, new ty(11))));
    public static final se4 m = new se4("event", o40.o(o40.n(v59.class, new ty(12))));
    public static final se4 n = new se4("analyticsLabel", o40.o(o40.n(v59.class, new ty(13))));
    public static final se4 o = new se4("campaignId", o40.o(o40.n(v59.class, new ty(14))));
    public static final se4 p = new se4("composerLabel", o40.o(o40.n(v59.class, new ty(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        gm7 gm7Var = (gm7) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, gm7Var.a);
        jz7Var.a(c, gm7Var.b);
        jz7Var.a(d, gm7Var.c);
        jz7Var.a(e, gm7Var.d);
        jz7Var.a(f, fm7.ANDROID);
        jz7Var.a(g, gm7Var.e);
        jz7Var.a(h, gm7Var.f);
        jz7Var.e(i, gm7Var.g);
        jz7Var.e(j, gm7Var.h);
        jz7Var.a(k, gm7Var.i);
        jz7Var.g(l, 0L);
        jz7Var.a(m, dm7.MESSAGE_DELIVERED);
        jz7Var.a(n, gm7Var.j);
        jz7Var.g(o, 0L);
        jz7Var.a(p, gm7Var.k);
    }
}
