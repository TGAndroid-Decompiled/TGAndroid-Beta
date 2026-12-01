package defpackage;
public final class l60 implements dv7 {
    public static final l60 a = new Object();
    public static final pc4 b = pc4.c("generator");
    public static final pc4 c = pc4.c("identifier");
    public static final pc4 d = pc4.c("appQualitySessionId");
    public static final pc4 e = pc4.c("startedAt");
    public static final pc4 f = pc4.c("endedAt");
    public static final pc4 g = pc4.c("crashed");
    public static final pc4 h = pc4.c("app");
    public static final pc4 i = pc4.c("user");
    public static final pc4 j = pc4.c("os");
    public static final pc4 k = pc4.c("device");
    public static final pc4 l = pc4.c("events");
    public static final pc4 m = pc4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        e13 e13Var = (e13) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((x80) e13Var).a);
        x80 x80Var = (x80) e13Var;
        ev7Var.a(c, x80Var.b.getBytes(f13.a));
        ev7Var.a(d, x80Var.c);
        ev7Var.g(e, x80Var.d);
        ev7Var.a(f, x80Var.e);
        ev7Var.d(g, x80Var.f);
        ev7Var.a(h, x80Var.g);
        ev7Var.a(i, x80Var.h);
        ev7Var.a(j, x80Var.i);
        ev7Var.a(k, x80Var.j);
        ev7Var.a(l, x80Var.k);
        ev7Var.e(m, x80Var.l);
    }
}
