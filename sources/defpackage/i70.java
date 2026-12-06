package defpackage;
public final class i70 implements nx7 {
    public static final i70 a = new Object();
    public static final yd4 b = yd4.c("type");
    public static final yd4 c = yd4.c("reason");
    public static final yd4 d = yd4.c("frames");
    public static final yd4 e = yd4.c("causedBy");
    public static final yd4 f = yd4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((ba0) n13Var).a);
        ba0 ba0Var = (ba0) n13Var;
        ox7Var.a(c, ba0Var.b);
        ox7Var.a(d, ba0Var.c);
        ox7Var.a(e, ba0Var.d);
        ox7Var.e(f, ba0Var.e);
    }
}
