package defpackage;
public final class j80 implements s08 {
    public static final j80 a = new Object();
    public static final lf4 b = lf4.c("name");
    public static final lf4 c = lf4.c("importance");
    public static final lf4 d = lf4.c("frames");

    @Override
    public final void a(Object obj, Object obj2) {
        l13 l13Var = (l13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((cb0) l13Var).a);
        cb0 cb0Var = (cb0) l13Var;
        t08Var.e(c, cb0Var.b);
        t08Var.a(d, cb0Var.c);
    }
}
