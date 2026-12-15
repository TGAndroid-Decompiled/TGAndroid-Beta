package defpackage;
public final class a70 implements iz7 {
    public static final a70 a = new Object();
    public static final se4 b = se4.c("pid");
    public static final se4 c = se4.c("processName");
    public static final se4 d = se4.c("reasonCode");
    public static final se4 e = se4.c("importance");
    public static final se4 f = se4.c("pss");
    public static final se4 g = se4.c("rss");
    public static final se4 h = se4.c("timestamp");
    public static final se4 i = se4.c("traceFile");
    public static final se4 j = se4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.e(b, ((o90) s13Var).a);
        o90 o90Var = (o90) s13Var;
        jz7Var.a(c, o90Var.b);
        jz7Var.e(d, o90Var.c);
        jz7Var.e(e, o90Var.d);
        jz7Var.g(f, o90Var.e);
        jz7Var.g(g, o90Var.f);
        jz7Var.g(h, o90Var.g);
        jz7Var.a(i, o90Var.h);
        jz7Var.a(j, o90Var.i);
    }
}
