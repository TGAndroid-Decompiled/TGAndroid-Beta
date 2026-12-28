package defpackage;
public final class d5h implements mz7 {
    public static final d5h a = new Object();
    public static final kf4 b = new kf4("logEventKey", h50.o(fhg.h(mkg.class, new hig(1))));
    public static final kf4 c = new kf4("eventCount", h50.o(fhg.h(mkg.class, new hig(2))));
    public static final kf4 d = new kf4("inferenceDurationStats", h50.o(fhg.h(mkg.class, new hig(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        wug wugVar = (wug) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, wugVar.a);
        nz7Var.a(c, wugVar.b);
        nz7Var.a(d, wugVar.c);
    }
}
