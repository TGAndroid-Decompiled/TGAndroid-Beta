package defpackage;
public final class u70 implements fz7 {
    public static final u70 a = new Object();
    public static final re4 b = re4.c("timestamp");
    public static final re4 c = re4.c("type");
    public static final re4 d = re4.c("app");
    public static final re4 e = re4.c("device");
    public static final re4 f = re4.c("log");
    public static final re4 g = re4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        gz7Var.a(c, ca0Var.b);
        gz7Var.a(d, ca0Var.c);
        gz7Var.a(e, ca0Var.d);
        gz7Var.a(f, ca0Var.e);
        gz7Var.a(g, ca0Var.f);
    }
}
