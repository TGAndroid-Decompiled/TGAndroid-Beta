package defpackage;
public final class e80 implements wv7 {
    public static final e80 a = new Object();
    public static final kd4 b = new kd4("projectNumber", z00.n(z00.m(w19.class, new iy(1))));
    public static final kd4 c = new kd4("messageId", z00.n(z00.m(w19.class, new iy(2))));
    public static final kd4 d = new kd4("instanceId", z00.n(z00.m(w19.class, new iy(3))));
    public static final kd4 e = new kd4("messageType", z00.n(z00.m(w19.class, new iy(4))));
    public static final kd4 f = new kd4("sdkPlatform", z00.n(z00.m(w19.class, new iy(5))));
    public static final kd4 g = new kd4("packageName", z00.n(z00.m(w19.class, new iy(6))));
    public static final kd4 h = new kd4("collapseKey", z00.n(z00.m(w19.class, new iy(7))));
    public static final kd4 i = new kd4("priority", z00.n(z00.m(w19.class, new iy(8))));
    public static final kd4 j = new kd4("ttl", z00.n(z00.m(w19.class, new iy(9))));
    public static final kd4 k = new kd4("topic", z00.n(z00.m(w19.class, new iy(10))));
    public static final kd4 l = new kd4("bulkId", z00.n(z00.m(w19.class, new iy(11))));
    public static final kd4 m = new kd4("event", z00.n(z00.m(w19.class, new iy(12))));
    public static final kd4 n = new kd4("analyticsLabel", z00.n(z00.m(w19.class, new iy(13))));
    public static final kd4 o = new kd4("campaignId", z00.n(z00.m(w19.class, new iy(14))));
    public static final kd4 p = new kd4("composerLabel", z00.n(z00.m(w19.class, new iy(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        sj7 sj7Var = (sj7) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, sj7Var.a);
        xv7Var.a(c, sj7Var.b);
        xv7Var.a(d, sj7Var.c);
        xv7Var.a(e, sj7Var.d);
        xv7Var.a(f, rj7.ANDROID);
        xv7Var.a(g, sj7Var.e);
        xv7Var.a(h, sj7Var.f);
        xv7Var.e(i, sj7Var.g);
        xv7Var.e(j, sj7Var.h);
        xv7Var.a(k, sj7Var.i);
        xv7Var.g(l, 0L);
        xv7Var.a(m, pj7.MESSAGE_DELIVERED);
        xv7Var.a(n, sj7Var.j);
        xv7Var.g(o, 0L);
        xv7Var.a(p, sj7Var.k);
    }
}
