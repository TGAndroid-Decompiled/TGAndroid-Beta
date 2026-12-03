package defpackage;
public final class e6f implements xv7 {
    public static final e6f a = new Object();
    public static final ld4 b = new ld4("inferenceCommonLogEvent", a10.n(zzb.p(ptd.class, new krd(1))));
    public static final ld4 c = new ld4("imageInfo", a10.n(zzb.p(ptd.class, new krd(2))));
    public static final ld4 d = new ld4("subjectSegmenterOptions", a10.n(zzb.p(ptd.class, new krd(3))));
    public static final ld4 e = new ld4("subjectInfos", a10.n(zzb.p(ptd.class, new krd(4))));
    public static final ld4 f = new ld4("qualityScores", a10.n(zzb.p(ptd.class, new krd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        qmf qmfVar = (qmf) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, qmfVar.a);
        yv7Var.a(c, qmfVar.b);
        yv7Var.a(d, qmfVar.c);
        yv7Var.a(e, qmfVar.d);
        yv7Var.a(f, qmfVar.e);
    }
}
