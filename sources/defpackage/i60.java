package defpackage;
public final class i60 implements dv7 {
    public static final i60 a = new Object();
    public static final pc4 b = pc4.c("identifier");
    public static final pc4 c = pc4.c("version");
    public static final pc4 d = pc4.c("displayVersion");
    public static final pc4 e = pc4.c("organization");
    public static final pc4 f = pc4.c("installationUuid");
    public static final pc4 g = pc4.c("developmentPlatform");
    public static final pc4 h = pc4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        m03 m03Var = (m03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((y80) m03Var).a);
        y80 y80Var = (y80) m03Var;
        ev7Var.a(c, y80Var.b);
        ev7Var.a(d, y80Var.c);
        ev7Var.a(e, null);
        ev7Var.a(f, y80Var.d);
        ev7Var.a(g, y80Var.e);
        ev7Var.a(h, y80Var.f);
    }
}
