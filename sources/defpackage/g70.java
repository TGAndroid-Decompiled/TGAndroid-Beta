package defpackage;
public final class g70 implements sy7 {
    public static final g70 a = new Object();
    public static final ce4 b = ce4.c("identifier");
    public static final ce4 c = ce4.c("version");
    public static final ce4 d = ce4.c("displayVersion");
    public static final ce4 e = ce4.c("organization");
    public static final ce4 f = ce4.c("installationUuid");
    public static final ce4 g = ce4.c("developmentPlatform");
    public static final ce4 h = ce4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((w90) p13Var).a);
        w90 w90Var = (w90) p13Var;
        ty7Var.a(c, w90Var.b);
        ty7Var.a(d, w90Var.c);
        ty7Var.a(e, null);
        ty7Var.a(f, w90Var.d);
        ty7Var.a(g, w90Var.e);
        ty7Var.a(h, w90Var.f);
    }
}
