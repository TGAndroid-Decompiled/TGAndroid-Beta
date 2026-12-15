package defpackage;
public final class k70 implements iz7 {
    public static final k70 a = new Object();
    public static final se4 b = se4.c("generator");
    public static final se4 c = se4.c("identifier");
    public static final se4 d = se4.c("appQualitySessionId");
    public static final se4 e = se4.c("startedAt");
    public static final se4 f = se4.c("endedAt");
    public static final se4 g = se4.c("crashed");
    public static final se4 h = se4.c("app");
    public static final se4 i = se4.c("user");
    public static final se4 j = se4.c("os");
    public static final se4 k = se4.c("device");
    public static final se4 l = se4.c("events");
    public static final se4 m = se4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        r23 r23Var = (r23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((w90) r23Var).a);
        w90 w90Var = (w90) r23Var;
        jz7Var.a(c, w90Var.b.getBytes(s23.a));
        jz7Var.a(d, w90Var.c);
        jz7Var.g(e, w90Var.d);
        jz7Var.a(f, w90Var.e);
        jz7Var.d(g, w90Var.f);
        jz7Var.a(h, w90Var.g);
        jz7Var.a(i, w90Var.h);
        jz7Var.a(j, w90Var.i);
        jz7Var.a(k, w90Var.j);
        jz7Var.a(l, w90Var.k);
        jz7Var.e(m, w90Var.l);
    }
}
