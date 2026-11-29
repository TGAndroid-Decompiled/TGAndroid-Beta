package defpackage;
public final class o80 implements et7 {
    public static final o80 a = new Object();
    public static final vb4 b = vb4.c("rolloutId");
    public static final vb4 c = vb4.c("parameterKey");
    public static final vb4 d = vb4.c("parameterValue");
    public static final vb4 e = vb4.c("variantId");
    public static final vb4 f = vb4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        sp9 sp9Var = (sp9) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((kb0) sp9Var).b);
        kb0 kb0Var = (kb0) sp9Var;
        ft7Var.a(c, kb0Var.c);
        ft7Var.a(d, kb0Var.d);
        ft7Var.a(e, kb0Var.e);
        ft7Var.g(f, kb0Var.f);
    }
}
