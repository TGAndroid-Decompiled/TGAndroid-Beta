package defpackage;
public final class f70 implements xv7 {
    public static final f70 a = new Object();
    public static final ld4 b = ld4.c("pc");
    public static final ld4 c = ld4.c("symbol");
    public static final ld4 d = ld4.c("file");
    public static final ld4 e = ld4.c("offset");
    public static final ld4 f = ld4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((z90) k13Var).a);
        z90 z90Var = (z90) k13Var;
        yv7Var.a(c, z90Var.b);
        yv7Var.a(d, z90Var.c);
        yv7Var.g(e, z90Var.d);
        yv7Var.e(f, z90Var.e);
    }
}
