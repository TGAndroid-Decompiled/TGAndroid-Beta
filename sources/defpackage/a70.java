package defpackage;
public final class a70 implements m08 {
    public static final a70 a = new Object();
    public static final pe4 b = pe4.c("pid");
    public static final pe4 c = pe4.c("processName");
    public static final pe4 d = pe4.c("reasonCode");
    public static final pe4 e = pe4.c("importance");
    public static final pe4 f = pe4.c("pss");
    public static final pe4 g = pe4.c("rss");
    public static final pe4 h = pe4.c("timestamp");
    public static final pe4 i = pe4.c("traceFile");
    public static final pe4 j = pe4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        q13 q13Var = (q13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.e(b, ((o90) q13Var).a);
        o90 o90Var = (o90) q13Var;
        n08Var.a(c, o90Var.b);
        n08Var.e(d, o90Var.c);
        n08Var.e(e, o90Var.d);
        n08Var.g(f, o90Var.e);
        n08Var.g(g, o90Var.f);
        n08Var.g(h, o90Var.g);
        n08Var.a(i, o90Var.h);
        n08Var.a(j, o90Var.i);
    }
}
