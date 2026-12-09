package defpackage;
public final class j70 implements sy7 {
    public static final j70 a = new Object();
    public static final ce4 b = ce4.c("generator");
    public static final ce4 c = ce4.c("identifier");
    public static final ce4 d = ce4.c("appQualitySessionId");
    public static final ce4 e = ce4.c("startedAt");
    public static final ce4 f = ce4.c("endedAt");
    public static final ce4 g = ce4.c("crashed");
    public static final ce4 h = ce4.c("app");
    public static final ce4 i = ce4.c("user");
    public static final ce4 j = ce4.c("os");
    public static final ce4 k = ce4.c("device");
    public static final ce4 l = ce4.c("events");
    public static final ce4 m = ce4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((v90) h23Var).a);
        v90 v90Var = (v90) h23Var;
        ty7Var.a(c, v90Var.b.getBytes(i23.a));
        ty7Var.a(d, v90Var.c);
        ty7Var.g(e, v90Var.d);
        ty7Var.a(f, v90Var.e);
        ty7Var.d(g, v90Var.f);
        ty7Var.a(h, v90Var.g);
        ty7Var.a(i, v90Var.h);
        ty7Var.a(j, v90Var.i);
        ty7Var.a(k, v90Var.j);
        ty7Var.a(l, v90Var.k);
        ty7Var.e(m, v90Var.l);
    }
}
