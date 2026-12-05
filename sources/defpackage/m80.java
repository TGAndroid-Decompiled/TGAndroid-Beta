package defpackage;
public final class m80 implements gx7 {
    public static final m80 a = new Object();
    public static final ud4 b = ud4.c("rolloutId");
    public static final ud4 c = ud4.c("parameterKey");
    public static final ud4 d = ud4.c("parameterValue");
    public static final ud4 e = ud4.c("variantId");
    public static final ud4 f = ud4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        pt9 pt9Var = (pt9) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((ib0) pt9Var).b);
        ib0 ib0Var = (ib0) pt9Var;
        hx7Var.a(c, ib0Var.c);
        hx7Var.a(d, ib0Var.d);
        hx7Var.a(e, ib0Var.e);
        hx7Var.g(f, ib0Var.f);
    }
}
