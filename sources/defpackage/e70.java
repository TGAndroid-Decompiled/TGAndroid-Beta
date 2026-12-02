package defpackage;
public final class e70 implements xv7 {
    public static final e70 a = new Object();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("importance");
    public static final ld4 d = ld4.c("frames");

    @Override
    public final void a(Object obj, Object obj2) {
        l13 l13Var = (l13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((x90) l13Var).a);
        x90 x90Var = (x90) l13Var;
        yv7Var.e(c, x90Var.b);
        yv7Var.a(d, x90Var.c);
    }
}
