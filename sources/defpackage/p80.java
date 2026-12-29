package defpackage;
public final class p80 implements s08 {
    public static final p80 a = new Object();
    public static final lf4 b = lf4.c("rolloutVariant");
    public static final lf4 c = lf4.c("parameterKey");
    public static final lf4 d = lf4.c("parameterValue");
    public static final lf4 e = lf4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((kb0) s13Var).a);
        kb0 kb0Var = (kb0) s13Var;
        t08Var.a(c, kb0Var.b);
        t08Var.a(d, kb0Var.c);
        t08Var.g(e, kb0Var.d);
    }
}
