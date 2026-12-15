package defpackage;
public final class q80 implements gz7 {
    public static final q80 a = new Object();
    public static final se4 b = new se4("projectNumber", o40.o(o40.n(t59.class, new ty(1))));
    public static final se4 c = new se4("messageId", o40.o(o40.n(t59.class, new ty(2))));
    public static final se4 d = new se4("instanceId", o40.o(o40.n(t59.class, new ty(3))));
    public static final se4 e = new se4("messageType", o40.o(o40.n(t59.class, new ty(4))));
    public static final se4 f = new se4("sdkPlatform", o40.o(o40.n(t59.class, new ty(5))));
    public static final se4 g = new se4("packageName", o40.o(o40.n(t59.class, new ty(6))));
    public static final se4 h = new se4("collapseKey", o40.o(o40.n(t59.class, new ty(7))));
    public static final se4 i = new se4("priority", o40.o(o40.n(t59.class, new ty(8))));
    public static final se4 j = new se4("ttl", o40.o(o40.n(t59.class, new ty(9))));
    public static final se4 k = new se4("topic", o40.o(o40.n(t59.class, new ty(10))));
    public static final se4 l = new se4("bulkId", o40.o(o40.n(t59.class, new ty(11))));
    public static final se4 m = new se4("event", o40.o(o40.n(t59.class, new ty(12))));
    public static final se4 n = new se4("analyticsLabel", o40.o(o40.n(t59.class, new ty(13))));
    public static final se4 o = new se4("campaignId", o40.o(o40.n(t59.class, new ty(14))));
    public static final se4 p = new se4("composerLabel", o40.o(o40.n(t59.class, new ty(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        em7 em7Var = (em7) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, em7Var.a);
        hz7Var.a(c, em7Var.b);
        hz7Var.a(d, em7Var.c);
        hz7Var.a(e, em7Var.d);
        hz7Var.a(f, dm7.ANDROID);
        hz7Var.a(g, em7Var.e);
        hz7Var.a(h, em7Var.f);
        hz7Var.e(i, em7Var.g);
        hz7Var.e(j, em7Var.h);
        hz7Var.a(k, em7Var.i);
        hz7Var.g(l, 0L);
        hz7Var.a(m, bm7.MESSAGE_DELIVERED);
        hz7Var.a(n, em7Var.j);
        hz7Var.g(o, 0L);
        hz7Var.a(p, em7Var.k);
    }
}
