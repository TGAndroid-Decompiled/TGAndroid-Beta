package defpackage;
public final class o70 implements xv7 {
    public static final o70 a = new Object();
    public static final ld4 b = ld4.c("platform");
    public static final ld4 c = ld4.c("version");
    public static final ld4 d = ld4.c("buildVersion");
    public static final ld4 e = ld4.c("jailbroken");

    @Override
    public final void a(Object obj, Object obj2) {
        w13 w13Var = (w13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.e(b, ((ka0) w13Var).a);
        ka0 ka0Var = (ka0) w13Var;
        yv7Var.a(c, ka0Var.b);
        yv7Var.a(d, ka0Var.c);
        yv7Var.d(e, ka0Var.d);
    }
}
