package defpackage;
public final class l70 implements xv7 {
    public static final l70 a = new Object();
    public static final ld4 b = ld4.c("rolloutVariant");
    public static final ld4 c = ld4.c("parameterKey");
    public static final ld4 d = ld4.c("parameterValue");
    public static final ld4 e = ld4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        t13 t13Var = (t13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((ga0) t13Var).a);
        ga0 ga0Var = (ga0) t13Var;
        yv7Var.a(c, ga0Var.b);
        yv7Var.a(d, ga0Var.c);
        yv7Var.g(e, ga0Var.d);
    }
}
