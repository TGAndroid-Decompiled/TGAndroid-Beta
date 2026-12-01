package defpackage;
public final class b60 implements dv7 {
    public static final b60 a = new Object();
    public static final pc4 b = pc4.c("pid");
    public static final pc4 c = pc4.c("processName");
    public static final pc4 d = pc4.c("reasonCode");
    public static final pc4 e = pc4.c("importance");
    public static final pc4 f = pc4.c("pss");
    public static final pc4 g = pc4.c("rss");
    public static final pc4 h = pc4.c("timestamp");
    public static final pc4 i = pc4.c("traceFile");
    public static final pc4 j = pc4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        f03 f03Var = (f03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.e(b, ((p80) f03Var).a);
        p80 p80Var = (p80) f03Var;
        ev7Var.a(c, p80Var.b);
        ev7Var.e(d, p80Var.c);
        ev7Var.e(e, p80Var.d);
        ev7Var.g(f, p80Var.e);
        ev7Var.g(g, p80Var.f);
        ev7Var.g(h, p80Var.g);
        ev7Var.a(i, p80Var.h);
        ev7Var.a(j, p80Var.i);
    }
}
