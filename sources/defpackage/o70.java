package defpackage;
public final class o70 implements lw7 {
    public static final o70 a = new Object();
    public static final hd4 b = hd4.c("pid");
    public static final hd4 c = hd4.c("processName");
    public static final hd4 d = hd4.c("reasonCode");
    public static final hd4 e = hd4.c("importance");
    public static final hd4 f = hd4.c("pss");
    public static final hd4 g = hd4.c("rss");
    public static final hd4 h = hd4.c("timestamp");
    public static final hd4 i = hd4.c("traceFile");
    public static final hd4 j = hd4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        jz2 jz2Var = (jz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.e(b, ((ca0) jz2Var).a);
        ca0 ca0Var = (ca0) jz2Var;
        mw7Var.a(c, ca0Var.b);
        mw7Var.e(d, ca0Var.c);
        mw7Var.e(e, ca0Var.d);
        mw7Var.g(f, ca0Var.e);
        mw7Var.g(g, ca0Var.f);
        mw7Var.g(h, ca0Var.g);
        mw7Var.a(i, ca0Var.h);
        mw7Var.a(j, ca0Var.i);
    }
}
