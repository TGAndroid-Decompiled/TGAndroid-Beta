package defpackage;
public final class v60 implements xv7 {
    public static final v60 a = new Object();
    public static final ld4 b = ld4.c("identifier");
    public static final ld4 c = ld4.c("version");
    public static final ld4 d = ld4.c("displayVersion");
    public static final ld4 e = ld4.c("organization");
    public static final ld4 f = ld4.c("installationUuid");
    public static final ld4 g = ld4.c("developmentPlatform");
    public static final ld4 h = ld4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        f13 f13Var = (f13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((l90) f13Var).a);
        l90 l90Var = (l90) f13Var;
        yv7Var.a(c, l90Var.b);
        yv7Var.a(d, l90Var.c);
        yv7Var.a(e, null);
        yv7Var.a(f, l90Var.d);
        yv7Var.a(g, l90Var.e);
        yv7Var.a(h, l90Var.f);
    }
}
