package defpackage;
public final class n80 implements mz7 {
    public static final n80 a = new Object();
    public static final kf4 b = kf4.c("timestamp");
    public static final kf4 c = kf4.c("type");
    public static final kf4 d = kf4.c("app");
    public static final kf4 e = kf4.c("device");
    public static final kf4 f = kf4.c("log");
    public static final kf4 g = kf4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        t13 t13Var = (t13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((va0) t13Var).a);
        va0 va0Var = (va0) t13Var;
        nz7Var.a(c, va0Var.b);
        nz7Var.a(d, va0Var.c);
        nz7Var.a(e, va0Var.d);
        nz7Var.a(f, va0Var.e);
        nz7Var.a(g, va0Var.f);
    }
}
