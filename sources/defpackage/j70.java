package defpackage;
public final class j70 implements xv7 {
    public static final j70 a = new Object();
    public static final ld4 b = ld4.c("timestamp");
    public static final ld4 c = ld4.c("type");
    public static final ld4 d = ld4.c("app");
    public static final ld4 e = ld4.c("device");
    public static final ld4 f = ld4.c("log");
    public static final ld4 g = ld4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        v13 v13Var = (v13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((r90) v13Var).a);
        r90 r90Var = (r90) v13Var;
        yv7Var.a(c, r90Var.b);
        yv7Var.a(d, r90Var.c);
        yv7Var.a(e, r90Var.d);
        yv7Var.a(f, r90Var.e);
        yv7Var.a(g, r90Var.f);
    }
}
