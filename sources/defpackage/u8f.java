package defpackage;
public final class u8f implements sy7 {
    public static final u8f a = new Object();
    public static final ce4 b = new ce4("inferenceCommonLogEvent", k10.n(kwb.p(dwd.class, new xtd(1))));
    public static final ce4 c = new ce4("imageInfo", k10.n(kwb.p(dwd.class, new xtd(2))));
    public static final ce4 d = new ce4("subjectSegmenterOptions", k10.n(kwb.p(dwd.class, new xtd(3))));
    public static final ce4 e = new ce4("subjectInfos", k10.n(kwb.p(dwd.class, new xtd(4))));
    public static final ce4 f = new ce4("qualityScores", k10.n(kwb.p(dwd.class, new xtd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        epf epfVar = (epf) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, epfVar.a);
        ty7Var.a(c, epfVar.b);
        ty7Var.a(d, epfVar.c);
        ty7Var.a(e, epfVar.d);
        ty7Var.a(f, epfVar.e);
    }
}
