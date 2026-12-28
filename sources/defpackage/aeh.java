package defpackage;
public final class aeh implements mz7 {
    public static final aeh a = new Object();
    public static final kf4 b = new kf4("maxMs", h50.o(fhg.h(mkg.class, new hig(1))));
    public static final kf4 c = new kf4("minMs", h50.o(fhg.h(mkg.class, new hig(2))));
    public static final kf4 d = new kf4("avgMs", h50.o(fhg.h(mkg.class, new hig(3))));
    public static final kf4 e = new kf4("firstQuartileMs", h50.o(fhg.h(mkg.class, new hig(4))));
    public static final kf4 f = new kf4("medianMs", h50.o(fhg.h(mkg.class, new hig(5))));
    public static final kf4 g = new kf4("thirdQuartileMs", h50.o(fhg.h(mkg.class, new hig(6))));

    @Override
    public final void a(Object obj, Object obj2) {
        f5i f5iVar = (f5i) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, f5iVar.a);
        nz7Var.a(c, f5iVar.b);
        nz7Var.a(d, f5iVar.c);
        nz7Var.a(e, f5iVar.d);
        nz7Var.a(f, f5iVar.e);
        nz7Var.a(g, f5iVar.f);
    }
}
