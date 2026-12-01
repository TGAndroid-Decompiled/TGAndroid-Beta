package defpackage;
public final class i60 implements gv7 {
    public static final i60 a = new Object();
    public static final qc4 b = qc4.c("identifier");
    public static final qc4 c = qc4.c("version");
    public static final qc4 d = qc4.c("displayVersion");
    public static final qc4 e = qc4.c("organization");
    public static final qc4 f = qc4.c("installationUuid");
    public static final qc4 g = qc4.c("developmentPlatform");
    public static final qc4 h = qc4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        m03 m03Var = (m03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((y80) m03Var).a);
        y80 y80Var = (y80) m03Var;
        hv7Var.a(c, y80Var.b);
        hv7Var.a(d, y80Var.c);
        hv7Var.a(e, null);
        hv7Var.a(f, y80Var.d);
        hv7Var.a(g, y80Var.e);
        hv7Var.a(h, y80Var.f);
    }
}
