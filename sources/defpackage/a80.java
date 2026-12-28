package defpackage;
public final class a80 implements mz7 {
    public static final a80 a = new Object();
    public static final kf4 b = kf4.c("identifier");
    public static final kf4 c = kf4.c("version");
    public static final kf4 d = kf4.c("displayVersion");
    public static final kf4 e = kf4.c("organization");
    public static final kf4 f = kf4.c("installationUuid");
    public static final kf4 g = kf4.c("developmentPlatform");
    public static final kf4 h = kf4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        e13 e13Var = (e13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((qa0) e13Var).a);
        qa0 qa0Var = (qa0) e13Var;
        nz7Var.a(c, qa0Var.b);
        nz7Var.a(d, qa0Var.c);
        nz7Var.a(e, null);
        nz7Var.a(f, qa0Var.d);
        nz7Var.a(g, qa0Var.e);
        nz7Var.a(h, qa0Var.f);
    }
}
