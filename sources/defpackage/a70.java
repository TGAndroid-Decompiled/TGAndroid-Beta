package defpackage;
public final class a70 implements cz7 {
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
        s13 s13Var = (s13) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.e(b, ((o90) s13Var).a);
        o90 o90Var = (o90) s13Var;
        dz7Var.a(c, o90Var.b);
        dz7Var.e(d, o90Var.c);
        dz7Var.e(e, o90Var.d);
        dz7Var.g(f, o90Var.e);
        dz7Var.g(g, o90Var.f);
        dz7Var.g(h, o90Var.g);
        dz7Var.a(i, o90Var.h);
        dz7Var.a(j, o90Var.i);
    }
}
