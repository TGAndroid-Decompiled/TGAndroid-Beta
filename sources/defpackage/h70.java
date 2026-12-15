package defpackage;
public final class h70 implements cz7 {
    public static final h70 a = new Object();
    public static final pe4 b = pe4.c("identifier");
    public static final pe4 c = pe4.c("version");
    public static final pe4 d = pe4.c("displayVersion");
    public static final pe4 e = pe4.c("organization");
    public static final pe4 f = pe4.c("installationUuid");
    public static final pe4 g = pe4.c("developmentPlatform");
    public static final pe4 h = pe4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((x90) z13Var).a);
        x90 x90Var = (x90) z13Var;
        dz7Var.a(c, x90Var.b);
        dz7Var.a(d, x90Var.c);
        dz7Var.a(e, null);
        dz7Var.a(f, x90Var.d);
        dz7Var.a(g, x90Var.e);
        dz7Var.a(h, x90Var.f);
    }
}
