package defpackage;
public final class sne implements m08 {
    public static final sne a = new Object();
    public static final pe4 b = new pe4("maxMs", o40.o(m0c.q(q3e.class, new i2e(1))));
    public static final pe4 c = new pe4("minMs", o40.o(m0c.q(q3e.class, new i2e(2))));
    public static final pe4 d = new pe4("avgMs", o40.o(m0c.q(q3e.class, new i2e(3))));
    public static final pe4 e = new pe4("firstQuartileMs", o40.o(m0c.q(q3e.class, new i2e(4))));
    public static final pe4 f = new pe4("medianMs", o40.o(m0c.q(q3e.class, new i2e(5))));
    public static final pe4 g = new pe4("thirdQuartileMs", o40.o(m0c.q(q3e.class, new i2e(6))));

    @Override
    public final void a(Object obj, Object obj2) {
        v8f v8fVar = (v8f) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, v8fVar.a);
        n08Var.a(c, v8fVar.b);
        n08Var.a(d, v8fVar.c);
        n08Var.a(e, v8fVar.d);
        n08Var.a(f, v8fVar.e);
        n08Var.a(g, v8fVar.f);
    }
}
