package defpackage;
public final class i80 implements s08 {
    public static final i80 a = new Object();
    public static final lf4 b = lf4.c("name");
    public static final lf4 c = lf4.c("code");
    public static final lf4 d = lf4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((bb0) j13Var).a);
        bb0 bb0Var = (bb0) j13Var;
        t08Var.a(c, bb0Var.b);
        t08Var.g(d, bb0Var.c);
    }
}
