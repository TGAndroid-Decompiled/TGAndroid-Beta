package defpackage;
public final class o70 implements m08 {
    public static final o70 a = new Object();
    public static final pe4 b = pe4.c("type");
    public static final pe4 c = pe4.c("reason");
    public static final pe4 d = pe4.c("frames");
    public static final pe4 e = pe4.c("causedBy");
    public static final pe4 f = pe4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        a23 a23Var = (a23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((ha0) a23Var).a);
        ha0 ha0Var = (ha0) a23Var;
        n08Var.a(c, ha0Var.b);
        n08Var.a(d, ha0Var.c);
        n08Var.a(e, ha0Var.d);
        n08Var.e(f, ha0Var.e);
    }
}
