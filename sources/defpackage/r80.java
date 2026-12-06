package defpackage;
public final class r80 implements nx7 {
    public static final r80 a = new Object();
    public static final yd4 b = yd4.c("rolloutId");
    public static final yd4 c = yd4.c("parameterKey");
    public static final yd4 d = yd4.c("parameterValue");
    public static final yd4 e = yd4.c("variantId");
    public static final yd4 f = yd4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        au9 au9Var = (au9) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((nb0) au9Var).b);
        nb0 nb0Var = (nb0) au9Var;
        ox7Var.a(c, nb0Var.c);
        ox7Var.a(d, nb0Var.d);
        ox7Var.a(e, nb0Var.e);
        ox7Var.g(f, nb0Var.f);
    }
}
