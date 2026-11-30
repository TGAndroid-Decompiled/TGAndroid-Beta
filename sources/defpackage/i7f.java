package defpackage;
public final class i7f implements cu7 {
    public static final i7f a = new Object();
    public static final ub4 b = new ub4("isForegroundConfidenceMaskEnabled", b00.n(irb.q(mrd.class, new hpd(1))));
    public static final ub4 c = new ub4("isForegroundBitmapEnabled", b00.n(irb.q(mrd.class, new hpd(2))));
    public static final ub4 d = new ub4("isMultipleSubjectsEnabled", b00.n(irb.q(mrd.class, new hpd(3))));
    public static final ub4 e = new ub4("isSubjectConfidenceMaskEnabled", b00.n(irb.q(mrd.class, new hpd(4))));
    public static final ub4 f = new ub4("isSubjectBitmapEnabled", b00.n(irb.q(mrd.class, new hpd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        tlf tlfVar = (tlf) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, tlfVar.a);
        du7Var.a(c, tlfVar.b);
        du7Var.a(d, tlfVar.c);
        du7Var.a(e, tlfVar.d);
        du7Var.a(f, tlfVar.e);
    }
}
