package defpackage;
public final class u70 implements iz7 {
    public static final u70 a = new Object();
    public static final se4 b = se4.c("timestamp");
    public static final se4 c = se4.c("type");
    public static final se4 d = se4.c("app");
    public static final se4 e = se4.c("device");
    public static final se4 f = se4.c("log");
    public static final se4 g = se4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        jz7Var.a(c, ca0Var.b);
        jz7Var.a(d, ca0Var.c);
        jz7Var.a(e, ca0Var.d);
        jz7Var.a(f, ca0Var.e);
        jz7Var.a(g, ca0Var.f);
    }
}
