package defpackage;
public final class l8f implements hv7 {
    public static final l8f a = new Object();
    public static final pc4 b = new pc4("isForegroundConfidenceMaskEnabled", m00.n(psb.q(rsd.class, new lqd(1))));
    public static final pc4 c = new pc4("isForegroundBitmapEnabled", m00.n(psb.q(rsd.class, new lqd(2))));
    public static final pc4 d = new pc4("isMultipleSubjectsEnabled", m00.n(psb.q(rsd.class, new lqd(3))));
    public static final pc4 e = new pc4("isSubjectConfidenceMaskEnabled", m00.n(psb.q(rsd.class, new lqd(4))));
    public static final pc4 f = new pc4("isSubjectBitmapEnabled", m00.n(psb.q(rsd.class, new lqd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        wmf wmfVar = (wmf) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, wmfVar.a);
        iv7Var.a(c, wmfVar.b);
        iv7Var.a(d, wmfVar.c);
        iv7Var.a(e, wmfVar.d);
        iv7Var.a(f, wmfVar.e);
    }
}
