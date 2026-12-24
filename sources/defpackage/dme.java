package defpackage;
public final class dme implements m08 {
    public static final dme a = new Object();
    public static final pe4 b = new pe4("logEventKey", o40.o(m0c.p(m1e.class, new gzd(1))));
    public static final pe4 c = new pe4("eventCount", o40.o(m0c.p(m1e.class, new gzd(2))));
    public static final pe4 d = new pe4("inferenceDurationStats", o40.o(m0c.p(m1e.class, new gzd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        vbe vbeVar = (vbe) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, vbeVar.a);
        n08Var.a(c, vbeVar.b);
        n08Var.a(d, vbeVar.c);
    }
}
