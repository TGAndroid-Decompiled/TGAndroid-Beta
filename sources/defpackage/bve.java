package defpackage;
public final class bve implements m08 {
    public static final bve a = new Object();
    public static final pe4 b = new pe4("maxMs", o40.o(m0c.p(m1e.class, new gzd(1))));
    public static final pe4 c = new pe4("minMs", o40.o(m0c.p(m1e.class, new gzd(2))));
    public static final pe4 d = new pe4("avgMs", o40.o(m0c.p(m1e.class, new gzd(3))));
    public static final pe4 e = new pe4("firstQuartileMs", o40.o(m0c.p(m1e.class, new gzd(4))));
    public static final pe4 f = new pe4("medianMs", o40.o(m0c.p(m1e.class, new gzd(5))));
    public static final pe4 g = new pe4("thirdQuartileMs", o40.o(m0c.p(m1e.class, new gzd(6))));

    @Override
    public final void a(Object obj, Object obj2) {
        fmf fmfVar = (fmf) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, fmfVar.a);
        n08Var.a(c, fmfVar.b);
        n08Var.a(d, fmfVar.c);
        n08Var.a(e, fmfVar.d);
        n08Var.a(f, fmfVar.e);
        n08Var.a(g, fmfVar.f);
    }
}
