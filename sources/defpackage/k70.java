package defpackage;
public final class k70 implements cz7 {
    public static final k70 a = new Object();
    public static final pe4 b = pe4.c("generator");
    public static final pe4 c = pe4.c("identifier");
    public static final pe4 d = pe4.c("appQualitySessionId");
    public static final pe4 e = pe4.c("startedAt");
    public static final pe4 f = pe4.c("endedAt");
    public static final pe4 g = pe4.c("crashed");
    public static final pe4 h = pe4.c("app");
    public static final pe4 i = pe4.c("user");
    public static final pe4 j = pe4.c("os");
    public static final pe4 k = pe4.c("device");
    public static final pe4 l = pe4.c("events");
    public static final pe4 m = pe4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        r23 r23Var = (r23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((w90) r23Var).a);
        w90 w90Var = (w90) r23Var;
        dz7Var.a(c, w90Var.b.getBytes(s23.a));
        dz7Var.a(d, w90Var.c);
        dz7Var.g(e, w90Var.d);
        dz7Var.a(f, w90Var.e);
        dz7Var.d(g, w90Var.f);
        dz7Var.a(h, w90Var.g);
        dz7Var.a(i, w90Var.h);
        dz7Var.a(j, w90Var.i);
        dz7Var.a(k, w90Var.j);
        dz7Var.a(l, w90Var.k);
        dz7Var.e(m, w90Var.l);
    }
}
