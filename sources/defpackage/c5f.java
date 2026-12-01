package defpackage;
public final class c5f implements dv7 {
    public static final c5f a = new Object();
    public static final pc4 b = new pc4("inferenceCommonLogEvent", m00.n(ksb.q(nsd.class, new hqd(1))));
    public static final pc4 c = new pc4("imageInfo", m00.n(ksb.q(nsd.class, new hqd(2))));
    public static final pc4 d = new pc4("subjectSegmenterOptions", m00.n(ksb.q(nsd.class, new hqd(3))));
    public static final pc4 e = new pc4("subjectInfos", m00.n(ksb.q(nsd.class, new hqd(4))));
    public static final pc4 f = new pc4("qualityScores", m00.n(ksb.q(nsd.class, new hqd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        nlf nlfVar = (nlf) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, nlfVar.a);
        ev7Var.a(c, nlfVar.b);
        ev7Var.a(d, nlfVar.c);
        ev7Var.a(e, nlfVar.d);
        ev7Var.a(f, nlfVar.e);
    }
}
