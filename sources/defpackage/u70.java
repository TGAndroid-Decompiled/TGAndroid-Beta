package defpackage;
public final class u70 implements cz7 {
    public static final u70 a = new Object();
    public static final pe4 b = pe4.c("timestamp");
    public static final pe4 c = pe4.c("type");
    public static final pe4 d = pe4.c("app");
    public static final pe4 e = pe4.c("device");
    public static final pe4 f = pe4.c("log");
    public static final pe4 g = pe4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        dz7Var.a(c, ca0Var.b);
        dz7Var.a(d, ca0Var.c);
        dz7Var.a(e, ca0Var.d);
        dz7Var.a(f, ca0Var.e);
        dz7Var.a(g, ca0Var.f);
    }
}
