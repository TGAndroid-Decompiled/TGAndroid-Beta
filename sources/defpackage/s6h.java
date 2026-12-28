package defpackage;
public final class s6h implements mz7 {
    public static final s6h a = new Object();
    public static final kf4 b = new kf4("maxMs", h50.o(fhg.i(qmg.class, new ilg(1))));
    public static final kf4 c = new kf4("minMs", h50.o(fhg.i(qmg.class, new ilg(2))));
    public static final kf4 d = new kf4("avgMs", h50.o(fhg.i(qmg.class, new ilg(3))));
    public static final kf4 e = new kf4("firstQuartileMs", h50.o(fhg.i(qmg.class, new ilg(4))));
    public static final kf4 f = new kf4("medianMs", h50.o(fhg.i(qmg.class, new ilg(5))));
    public static final kf4 g = new kf4("thirdQuartileMs", h50.o(fhg.i(qmg.class, new ilg(6))));

    @Override
    public final void a(Object obj, Object obj2) {
        urh urhVar = (urh) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, urhVar.a);
        nz7Var.a(c, urhVar.b);
        nz7Var.a(d, urhVar.c);
        nz7Var.a(e, urhVar.d);
        nz7Var.a(f, urhVar.e);
        nz7Var.a(g, urhVar.f);
    }
}
