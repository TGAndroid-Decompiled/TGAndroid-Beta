package defpackage;
public final class v70 implements lw7 {
    public static final v70 a = new Object();
    public static final hd4 b = hd4.c("identifier");
    public static final hd4 c = hd4.c("version");
    public static final hd4 d = hd4.c("displayVersion");
    public static final hd4 e = hd4.c("organization");
    public static final hd4 f = hd4.c("installationUuid");
    public static final hd4 g = hd4.c("developmentPlatform");
    public static final hd4 h = hd4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        qz2 qz2Var = (qz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((la0) qz2Var).a);
        la0 la0Var = (la0) qz2Var;
        mw7Var.a(c, la0Var.b);
        mw7Var.a(d, la0Var.c);
        mw7Var.a(e, null);
        mw7Var.a(f, la0Var.d);
        mw7Var.a(g, la0Var.e);
        mw7Var.a(h, la0Var.f);
    }
}
