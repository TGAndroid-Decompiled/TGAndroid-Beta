package defpackage;
public final class e3f implements k68 {
    public static final e3f a = new Object();
    public static final hj4 b = new hj4("maxMs", y50.o(u9e.h(o9e.class, new j7e(1))));
    public static final hj4 c = new hj4("minMs", y50.o(u9e.h(o9e.class, new j7e(2))));
    public static final hj4 d = new hj4("avgMs", y50.o(u9e.h(o9e.class, new j7e(3))));
    public static final hj4 e = new hj4("firstQuartileMs", y50.o(u9e.h(o9e.class, new j7e(4))));
    public static final hj4 f = new hj4("medianMs", y50.o(u9e.h(o9e.class, new j7e(5))));
    public static final hj4 g = new hj4("thirdQuartileMs", y50.o(u9e.h(o9e.class, new j7e(6))));

    @Override
    public final void a(Object obj, Object obj2) {
        huf hufVar = (huf) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, hufVar.a);
        l68Var.a(c, hufVar.b);
        l68Var.a(d, hufVar.c);
        l68Var.a(e, hufVar.d);
        l68Var.a(f, hufVar.e);
        l68Var.a(g, hufVar.f);
    }
}
