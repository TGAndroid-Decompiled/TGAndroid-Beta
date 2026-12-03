package defpackage;
public final class f80 implements xv7 {
    public static final f80 a = new Object();
    public static final ld4 b = new ld4("projectNumber", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("messageId", a10.n(a10.m(x19.class, new jy(2))));
    public static final ld4 d = new ld4("instanceId", a10.n(a10.m(x19.class, new jy(3))));
    public static final ld4 e = new ld4("messageType", a10.n(a10.m(x19.class, new jy(4))));
    public static final ld4 f = new ld4("sdkPlatform", a10.n(a10.m(x19.class, new jy(5))));
    public static final ld4 g = new ld4("packageName", a10.n(a10.m(x19.class, new jy(6))));
    public static final ld4 h = new ld4("collapseKey", a10.n(a10.m(x19.class, new jy(7))));
    public static final ld4 i = new ld4("priority", a10.n(a10.m(x19.class, new jy(8))));
    public static final ld4 j = new ld4("ttl", a10.n(a10.m(x19.class, new jy(9))));
    public static final ld4 k = new ld4("topic", a10.n(a10.m(x19.class, new jy(10))));
    public static final ld4 l = new ld4("bulkId", a10.n(a10.m(x19.class, new jy(11))));
    public static final ld4 m = new ld4("event", a10.n(a10.m(x19.class, new jy(12))));
    public static final ld4 n = new ld4("analyticsLabel", a10.n(a10.m(x19.class, new jy(13))));
    public static final ld4 o = new ld4("campaignId", a10.n(a10.m(x19.class, new jy(14))));
    public static final ld4 p = new ld4("composerLabel", a10.n(a10.m(x19.class, new jy(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        tj7 tj7Var = (tj7) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, tj7Var.a);
        yv7Var.a(c, tj7Var.b);
        yv7Var.a(d, tj7Var.c);
        yv7Var.a(e, tj7Var.d);
        yv7Var.a(f, sj7.ANDROID);
        yv7Var.a(g, tj7Var.e);
        yv7Var.a(h, tj7Var.f);
        yv7Var.e(i, tj7Var.g);
        yv7Var.e(j, tj7Var.h);
        yv7Var.a(k, tj7Var.i);
        yv7Var.g(l, 0L);
        yv7Var.a(m, qj7.MESSAGE_DELIVERED);
        yv7Var.a(n, tj7Var.j);
        yv7Var.g(o, 0L);
        yv7Var.a(p, tj7Var.k);
    }
}
