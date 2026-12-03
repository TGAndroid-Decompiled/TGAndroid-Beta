package defpackage;
public final class v60 implements wv7 {
    public static final v60 a = new Object();
    public static final kd4 b = kd4.c("identifier");
    public static final kd4 c = kd4.c("version");
    public static final kd4 d = kd4.c("displayVersion");
    public static final kd4 e = kd4.c("organization");
    public static final kd4 f = kd4.c("installationUuid");
    public static final kd4 g = kd4.c("developmentPlatform");
    public static final kd4 h = kd4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        f13 f13Var = (f13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((l90) f13Var).a);
        l90 l90Var = (l90) f13Var;
        xv7Var.a(c, l90Var.b);
        xv7Var.a(d, l90Var.c);
        xv7Var.a(e, null);
        xv7Var.a(f, l90Var.d);
        xv7Var.a(g, l90Var.e);
        xv7Var.a(h, l90Var.f);
    }
}
