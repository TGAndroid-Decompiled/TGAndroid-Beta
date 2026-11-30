package defpackage;
public final class l60 implements us7 {
    public static final l60 a = new Object();
    public static final ob4 b = ob4.c("timestamp");
    public static final ob4 c = ob4.c("type");
    public static final ob4 d = ob4.c("app");
    public static final ob4 e = ob4.c("device");
    public static final ob4 f = ob4.c("log");
    public static final ob4 g = ob4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        h03 h03Var = (h03) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.g(b, ((t80) h03Var).a);
        t80 t80Var = (t80) h03Var;
        vs7Var.a(c, t80Var.b);
        vs7Var.a(d, t80Var.c);
        vs7Var.a(e, t80Var.d);
        vs7Var.a(f, t80Var.e);
        vs7Var.a(g, t80Var.f);
    }
}
