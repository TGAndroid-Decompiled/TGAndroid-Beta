package defpackage;
public final class a70 implements fz7 {
    public static final a70 a = new Object();
    public static final re4 b = re4.c("pid");
    public static final re4 c = re4.c("processName");
    public static final re4 d = re4.c("reasonCode");
    public static final re4 e = re4.c("importance");
    public static final re4 f = re4.c("pss");
    public static final re4 g = re4.c("rss");
    public static final re4 h = re4.c("timestamp");
    public static final re4 i = re4.c("traceFile");
    public static final re4 j = re4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.e(b, ((o90) s13Var).a);
        o90 o90Var = (o90) s13Var;
        gz7Var.a(c, o90Var.b);
        gz7Var.e(d, o90Var.c);
        gz7Var.e(e, o90Var.d);
        gz7Var.g(f, o90Var.e);
        gz7Var.g(g, o90Var.f);
        gz7Var.g(h, o90Var.g);
        gz7Var.a(i, o90Var.h);
        gz7Var.a(j, o90Var.i);
    }
}
