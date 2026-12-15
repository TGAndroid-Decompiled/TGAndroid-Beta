package defpackage;
public final class u70 implements gz7 {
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
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        hz7Var.a(c, ca0Var.b);
        hz7Var.a(d, ca0Var.c);
        hz7Var.a(e, ca0Var.d);
        hz7Var.a(f, ca0Var.e);
        hz7Var.a(g, ca0Var.f);
    }
}
