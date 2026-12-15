package defpackage;
public final class h70 implements iz7 {
    public static final h70 a = new Object();
    public static final se4 b = se4.c("identifier");
    public static final se4 c = se4.c("version");
    public static final se4 d = se4.c("displayVersion");
    public static final se4 e = se4.c("organization");
    public static final se4 f = se4.c("installationUuid");
    public static final se4 g = se4.c("developmentPlatform");
    public static final se4 h = se4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((x90) z13Var).a);
        x90 x90Var = (x90) z13Var;
        jz7Var.a(c, x90Var.b);
        jz7Var.a(d, x90Var.c);
        jz7Var.a(e, null);
        jz7Var.a(f, x90Var.d);
        jz7Var.a(g, x90Var.e);
        jz7Var.a(h, x90Var.f);
    }
}
