package defpackage;
public final class n80 implements s08 {
    public static final n80 a = new Object();
    public static final lf4 b = lf4.c("timestamp");
    public static final lf4 c = lf4.c("type");
    public static final lf4 d = lf4.c("app");
    public static final lf4 e = lf4.c("device");
    public static final lf4 f = lf4.c("log");
    public static final lf4 g = lf4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ((va0) u13Var).a);
        va0 va0Var = (va0) u13Var;
        t08Var.a(c, va0Var.b);
        t08Var.a(d, va0Var.c);
        t08Var.a(e, va0Var.d);
        t08Var.a(f, va0Var.e);
        t08Var.a(g, va0Var.f);
    }
}
