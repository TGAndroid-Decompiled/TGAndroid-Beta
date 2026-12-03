package defpackage;
public final class a70 implements xv7 {
    public static final a70 a = new Object();
    public static final ld4 b = ld4.c("execution");
    public static final ld4 c = ld4.c("customAttributes");
    public static final ld4 d = ld4.c("internalKeys");
    public static final ld4 e = ld4.c("background");
    public static final ld4 f = ld4.c("currentProcessDetails");
    public static final ld4 g = ld4.c("appProcessDetails");
    public static final ld4 h = ld4.c("uiOrientation");

    @Override
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((t90) p13Var).a);
        t90 t90Var = (t90) p13Var;
        yv7Var.a(c, t90Var.b);
        yv7Var.a(d, t90Var.c);
        yv7Var.a(e, t90Var.d);
        yv7Var.a(f, t90Var.e);
        yv7Var.a(g, t90Var.f);
        yv7Var.e(h, t90Var.g);
    }
}
