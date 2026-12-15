package defpackage;
public final class k70 implements fz7 {
    public static final k70 a = new Object();
    public static final re4 b = re4.c("generator");
    public static final re4 c = re4.c("identifier");
    public static final re4 d = re4.c("appQualitySessionId");
    public static final re4 e = re4.c("startedAt");
    public static final re4 f = re4.c("endedAt");
    public static final re4 g = re4.c("crashed");
    public static final re4 h = re4.c("app");
    public static final re4 i = re4.c("user");
    public static final re4 j = re4.c("os");
    public static final re4 k = re4.c("device");
    public static final re4 l = re4.c("events");
    public static final re4 m = re4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        r23 r23Var = (r23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((w90) r23Var).a);
        w90 w90Var = (w90) r23Var;
        gz7Var.a(c, w90Var.b.getBytes(s23.a));
        gz7Var.a(d, w90Var.c);
        gz7Var.g(e, w90Var.d);
        gz7Var.a(f, w90Var.e);
        gz7Var.d(g, w90Var.f);
        gz7Var.a(h, w90Var.g);
        gz7Var.a(i, w90Var.h);
        gz7Var.a(j, w90Var.i);
        gz7Var.a(k, w90Var.j);
        gz7Var.a(l, w90Var.k);
        gz7Var.e(m, w90Var.l);
    }
}
