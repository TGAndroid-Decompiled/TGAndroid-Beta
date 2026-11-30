package defpackage;
public final class g60 implements cu7 {
    public static final g60 a = new Object();
    public static final ub4 b = ub4.c("name");
    public static final ub4 c = ub4.c("code");
    public static final ub4 d = ub4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        xz2 xz2Var = (xz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((z80) xz2Var).a);
        z80 z80Var = (z80) xz2Var;
        du7Var.a(c, z80Var.b);
        du7Var.g(d, z80Var.c);
    }
}
