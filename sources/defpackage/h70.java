package defpackage;
public final class h70 implements fz7 {
    public static final h70 a = new Object();
    public static final re4 b = re4.c("identifier");
    public static final re4 c = re4.c("version");
    public static final re4 d = re4.c("displayVersion");
    public static final re4 e = re4.c("organization");
    public static final re4 f = re4.c("installationUuid");
    public static final re4 g = re4.c("developmentPlatform");
    public static final re4 h = re4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((x90) z13Var).a);
        x90 x90Var = (x90) z13Var;
        gz7Var.a(c, x90Var.b);
        gz7Var.a(d, x90Var.c);
        gz7Var.a(e, null);
        gz7Var.a(f, x90Var.d);
        gz7Var.a(g, x90Var.e);
        gz7Var.a(h, x90Var.f);
    }
}
