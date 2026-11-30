package defpackage;
public final class b60 implements us7 {
    public static final b60 a = new Object();
    public static final ob4 b = ob4.c("generator");
    public static final ob4 c = ob4.c("identifier");
    public static final ob4 d = ob4.c("appQualitySessionId");
    public static final ob4 e = ob4.c("startedAt");
    public static final ob4 f = ob4.c("endedAt");
    public static final ob4 g = ob4.c("crashed");
    public static final ob4 h = ob4.c("app");
    public static final ob4 i = ob4.c("user");
    public static final ob4 j = ob4.c("os");
    public static final ob4 k = ob4.c("device");
    public static final ob4 l = ob4.c("events");
    public static final ob4 m = ob4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        k03 k03Var = (k03) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((n80) k03Var).a);
        n80 n80Var = (n80) k03Var;
        vs7Var.a(c, n80Var.b.getBytes(l03.a));
        vs7Var.a(d, n80Var.c);
        vs7Var.g(e, n80Var.d);
        vs7Var.a(f, n80Var.e);
        vs7Var.d(g, n80Var.f);
        vs7Var.a(h, n80Var.g);
        vs7Var.a(i, n80Var.h);
        vs7Var.a(j, n80Var.i);
        vs7Var.a(k, n80Var.j);
        vs7Var.a(l, n80Var.k);
        vs7Var.e(m, n80Var.l);
    }
}
