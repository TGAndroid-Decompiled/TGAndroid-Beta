package defpackage;
public final class i5f implements dv7 {
    public static final i5f a = new Object();
    public static final pc4 b = new pc4("errorCode", m00.n(ksb.q(nsd.class, new hqd(1))));
    public static final pc4 c = new pc4("durationMs", m00.n(ksb.q(nsd.class, new hqd(2))));
    public static final pc4 d = new pc4("subjectSegmenterOptions", m00.n(ksb.q(nsd.class, new hqd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        qlf qlfVar = (qlf) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, qlfVar.a);
        ev7Var.a(c, qlfVar.b);
        ev7Var.a(d, qlfVar.c);
    }
}
