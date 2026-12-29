package defpackage;
public final class k80 implements s08 {
    public static final k80 a = new Object();
    public static final lf4 b = lf4.c("pc");
    public static final lf4 c = lf4.c("symbol");
    public static final lf4 d = lf4.c("file");
    public static final lf4 e = lf4.c("offset");
    public static final lf4 f = lf4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ((eb0) k13Var).a);
        eb0 eb0Var = (eb0) k13Var;
        t08Var.a(c, eb0Var.b);
        t08Var.a(d, eb0Var.c);
        t08Var.g(e, eb0Var.d);
        t08Var.e(f, eb0Var.e);
    }
}
