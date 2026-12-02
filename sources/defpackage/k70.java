package defpackage;
public final class k70 implements xv7 {
    public static final k70 a = new Object();
    public static final ld4 b = ld4.c("rolloutVariant");
    public static final ld4 c = ld4.c("parameterKey");
    public static final ld4 d = ld4.c("parameterValue");
    public static final ld4 e = ld4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((fa0) s13Var).a);
        fa0 fa0Var = (fa0) s13Var;
        yv7Var.a(c, fa0Var.b);
        yv7Var.a(d, fa0Var.c);
        yv7Var.g(e, fa0Var.d);
    }
}
