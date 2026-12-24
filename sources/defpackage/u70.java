package defpackage;
public final class u70 implements m08 {
    public static final u70 a = new Object();
    public static final pe4 b = pe4.c("timestamp");
    public static final pe4 c = pe4.c("type");
    public static final pe4 d = pe4.c("app");
    public static final pe4 e = pe4.c("device");
    public static final pe4 f = pe4.c("log");
    public static final pe4 g = pe4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        m23 m23Var = (m23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ((ca0) m23Var).a);
        ca0 ca0Var = (ca0) m23Var;
        n08Var.a(c, ca0Var.b);
        n08Var.a(d, ca0Var.c);
        n08Var.a(e, ca0Var.d);
        n08Var.a(f, ca0Var.e);
        n08Var.a(g, ca0Var.f);
    }
}
