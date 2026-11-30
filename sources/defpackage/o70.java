package defpackage;
public final class o70 implements cu7 {
    public static final o70 a = new Object();
    public static final ub4 b = ub4.c("rolloutId");
    public static final ub4 c = ub4.c("parameterKey");
    public static final ub4 d = ub4.c("parameterValue");
    public static final ub4 e = ub4.c("variantId");
    public static final ub4 f = ub4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        qq9 qq9Var = (qq9) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((ka0) qq9Var).b);
        ka0 ka0Var = (ka0) qq9Var;
        du7Var.a(c, ka0Var.c);
        du7Var.a(d, ka0Var.d);
        du7Var.a(e, ka0Var.e);
        du7Var.g(f, ka0Var.f);
    }
}
