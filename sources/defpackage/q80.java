package defpackage;
public final class q80 implements fz7 {
    public static final q80 a = new Object();
    public static final re4 b = new re4("projectNumber", o40.o(o40.n(s59.class, new ty(1))));
    public static final re4 c = new re4("messageId", o40.o(o40.n(s59.class, new ty(2))));
    public static final re4 d = new re4("instanceId", o40.o(o40.n(s59.class, new ty(3))));
    public static final re4 e = new re4("messageType", o40.o(o40.n(s59.class, new ty(4))));
    public static final re4 f = new re4("sdkPlatform", o40.o(o40.n(s59.class, new ty(5))));
    public static final re4 g = new re4("packageName", o40.o(o40.n(s59.class, new ty(6))));
    public static final re4 h = new re4("collapseKey", o40.o(o40.n(s59.class, new ty(7))));
    public static final re4 i = new re4("priority", o40.o(o40.n(s59.class, new ty(8))));
    public static final re4 j = new re4("ttl", o40.o(o40.n(s59.class, new ty(9))));
    public static final re4 k = new re4("topic", o40.o(o40.n(s59.class, new ty(10))));
    public static final re4 l = new re4("bulkId", o40.o(o40.n(s59.class, new ty(11))));
    public static final re4 m = new re4("event", o40.o(o40.n(s59.class, new ty(12))));
    public static final re4 n = new re4("analyticsLabel", o40.o(o40.n(s59.class, new ty(13))));
    public static final re4 o = new re4("campaignId", o40.o(o40.n(s59.class, new ty(14))));
    public static final re4 p = new re4("composerLabel", o40.o(o40.n(s59.class, new ty(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        dm7 dm7Var = (dm7) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, dm7Var.a);
        gz7Var.a(c, dm7Var.b);
        gz7Var.a(d, dm7Var.c);
        gz7Var.a(e, dm7Var.d);
        gz7Var.a(f, cm7.ANDROID);
        gz7Var.a(g, dm7Var.e);
        gz7Var.a(h, dm7Var.f);
        gz7Var.e(i, dm7Var.g);
        gz7Var.e(j, dm7Var.h);
        gz7Var.a(k, dm7Var.i);
        gz7Var.g(l, 0L);
        gz7Var.a(m, am7.MESSAGE_DELIVERED);
        gz7Var.a(n, dm7Var.j);
        gz7Var.g(o, 0L);
        gz7Var.a(p, dm7Var.k);
    }
}
