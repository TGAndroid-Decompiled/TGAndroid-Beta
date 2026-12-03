package defpackage;
public final class e6f implements wv7 {
    public static final e6f a = new Object();
    public static final kd4 b = new kd4("inferenceCommonLogEvent", z00.n(ttb.p(ptd.class, new krd(1))));
    public static final kd4 c = new kd4("imageInfo", z00.n(ttb.p(ptd.class, new krd(2))));
    public static final kd4 d = new kd4("subjectSegmenterOptions", z00.n(ttb.p(ptd.class, new krd(3))));
    public static final kd4 e = new kd4("subjectInfos", z00.n(ttb.p(ptd.class, new krd(4))));
    public static final kd4 f = new kd4("qualityScores", z00.n(ttb.p(ptd.class, new krd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        qmf qmfVar = (qmf) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, qmfVar.a);
        xv7Var.a(c, qmfVar.b);
        xv7Var.a(d, qmfVar.c);
        xv7Var.a(e, qmfVar.d);
        xv7Var.a(f, qmfVar.e);
    }
}
