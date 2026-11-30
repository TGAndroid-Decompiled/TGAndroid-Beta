package defpackage;
public final class o4e implements cu7 {
    public static final o4e a = new Object();
    public static final ub4 b = new ub4("logEventKey", b00.n(irb.r(qtd.class, new isd(1))));
    public static final ub4 c = new ub4("eventCount", b00.n(irb.r(qtd.class, new isd(2))));
    public static final ub4 d = new ub4("inferenceDurationStats", b00.n(irb.r(qtd.class, new isd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        uyd uydVar = (uyd) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, uydVar.a);
        du7Var.a(c, uydVar.b);
        du7Var.a(d, uydVar.c);
    }
}
