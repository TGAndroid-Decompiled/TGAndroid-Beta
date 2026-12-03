package defpackage;
public final class g70 implements xv7 {
    public static final g70 a = new Object();
    public static final ld4 b = ld4.c("pc");
    public static final ld4 c = ld4.c("symbol");
    public static final ld4 d = ld4.c("file");
    public static final ld4 e = ld4.c("offset");
    public static final ld4 f = ld4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        l13 l13Var = (l13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((aa0) l13Var).a);
        aa0 aa0Var = (aa0) l13Var;
        yv7Var.a(c, aa0Var.b);
        yv7Var.a(d, aa0Var.c);
        yv7Var.g(e, aa0Var.d);
        yv7Var.e(f, aa0Var.e);
    }
}
