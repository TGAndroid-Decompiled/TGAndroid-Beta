package defpackage;
public final class v60 implements hv7 {
    public static final v60 a = new Object();
    public static final pc4 b = pc4.c("timestamp");
    public static final pc4 c = pc4.c("type");
    public static final pc4 d = pc4.c("app");
    public static final pc4 e = pc4.c("device");
    public static final pc4 f = pc4.c("log");
    public static final pc4 g = pc4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        b13 b13Var = (b13) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, ((d90) b13Var).a);
        d90 d90Var = (d90) b13Var;
        iv7Var.a(c, d90Var.b);
        iv7Var.a(d, d90Var.c);
        iv7Var.a(e, d90Var.d);
        iv7Var.a(f, d90Var.e);
        iv7Var.a(g, d90Var.f);
    }
}
