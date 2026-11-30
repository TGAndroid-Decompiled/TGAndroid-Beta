package defpackage;
public final class f60 implements cu7 {
    public static final f60 a = new Object();
    public static final ub4 b = ub4.c("type");
    public static final ub4 c = ub4.c("reason");
    public static final ub4 d = ub4.c("frames");
    public static final ub4 e = ub4.c("causedBy");
    public static final ub4 f = ub4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        wz2 wz2Var = (wz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((y80) wz2Var).a);
        y80 y80Var = (y80) wz2Var;
        du7Var.a(c, y80Var.b);
        du7Var.a(d, y80Var.c);
        du7Var.a(e, y80Var.d);
        du7Var.e(f, y80Var.e);
    }
}
