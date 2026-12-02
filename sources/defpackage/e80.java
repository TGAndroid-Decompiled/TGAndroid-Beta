package defpackage;
public final class e80 implements xv7 {
    public static final e80 a = new Object();
    public static final ld4 b = new ld4("projectNumber", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("messageId", z00.n(z00.m(x19.class, new iy(2))));
    public static final ld4 d = new ld4("instanceId", z00.n(z00.m(x19.class, new iy(3))));
    public static final ld4 e = new ld4("messageType", z00.n(z00.m(x19.class, new iy(4))));
    public static final ld4 f = new ld4("sdkPlatform", z00.n(z00.m(x19.class, new iy(5))));
    public static final ld4 g = new ld4("packageName", z00.n(z00.m(x19.class, new iy(6))));
    public static final ld4 h = new ld4("collapseKey", z00.n(z00.m(x19.class, new iy(7))));
    public static final ld4 i = new ld4("priority", z00.n(z00.m(x19.class, new iy(8))));
    public static final ld4 j = new ld4("ttl", z00.n(z00.m(x19.class, new iy(9))));
    public static final ld4 k = new ld4("topic", z00.n(z00.m(x19.class, new iy(10))));
    public static final ld4 l = new ld4("bulkId", z00.n(z00.m(x19.class, new iy(11))));
    public static final ld4 m = new ld4("event", z00.n(z00.m(x19.class, new iy(12))));
    public static final ld4 n = new ld4("analyticsLabel", z00.n(z00.m(x19.class, new iy(13))));
    public static final ld4 o = new ld4("campaignId", z00.n(z00.m(x19.class, new iy(14))));
    public static final ld4 p = new ld4("composerLabel", z00.n(z00.m(x19.class, new iy(15))));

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
