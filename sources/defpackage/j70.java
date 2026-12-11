package defpackage;
public final class j70 implements fy7 {
    public static final j70 a = new Object();
    public static final be4 b = be4.c("generator");
    public static final be4 c = be4.c("identifier");
    public static final be4 d = be4.c("appQualitySessionId");
    public static final be4 e = be4.c("startedAt");
    public static final be4 f = be4.c("endedAt");
    public static final be4 g = be4.c("crashed");
    public static final be4 h = be4.c("app");
    public static final be4 i = be4.c("user");
    public static final be4 j = be4.c("os");
    public static final be4 k = be4.c("device");
    public static final be4 l = be4.c("events");
    public static final be4 m = be4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        f23 f23Var = (f23) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, ((v90) f23Var).a);
        v90 v90Var = (v90) f23Var;
        gy7Var.a(c, v90Var.b.getBytes(g23.a));
        gy7Var.a(d, v90Var.c);
        gy7Var.g(e, v90Var.d);
        gy7Var.a(f, v90Var.e);
        gy7Var.d(g, v90Var.f);
        gy7Var.a(h, v90Var.g);
        gy7Var.a(i, v90Var.h);
        gy7Var.a(j, v90Var.i);
        gy7Var.a(k, v90Var.j);
        gy7Var.a(l, v90Var.k);
        gy7Var.e(m, v90Var.l);
    }
}
