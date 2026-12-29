package defpackage;
public final class l80 implements s08 {
    public static final l80 a = new Object();
    public static final lf4 b = lf4.c("processName");
    public static final lf4 c = lf4.c("pid");
    public static final lf4 d = lf4.c("importance");
    public static final lf4 e = lf4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((fb0) n13Var).a);
        fb0 fb0Var = (fb0) n13Var;
        t08Var.e(c, fb0Var.b);
        t08Var.e(d, fb0Var.c);
        t08Var.d(e, fb0Var.d);
    }
}
