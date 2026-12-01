package defpackage;
public final class h8f implements dv7 {
    public static final h8f a = new Object();
    public static final pc4 b = new pc4("isForegroundConfidenceMaskEnabled", m00.n(ksb.q(nsd.class, new hqd(1))));
    public static final pc4 c = new pc4("isForegroundBitmapEnabled", m00.n(ksb.q(nsd.class, new hqd(2))));
    public static final pc4 d = new pc4("isMultipleSubjectsEnabled", m00.n(ksb.q(nsd.class, new hqd(3))));
    public static final pc4 e = new pc4("isSubjectConfidenceMaskEnabled", m00.n(ksb.q(nsd.class, new hqd(4))));
    public static final pc4 f = new pc4("isSubjectBitmapEnabled", m00.n(ksb.q(nsd.class, new hqd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        smf smfVar = (smf) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, smfVar.a);
        ev7Var.a(c, smfVar.b);
        ev7Var.a(d, smfVar.c);
        ev7Var.a(e, smfVar.d);
        ev7Var.a(f, smfVar.e);
    }
}
