package defpackage;
public final class e70 implements xv7 {
    public static final e70 a = new Object();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("code");
    public static final ld4 d = ld4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((x90) k13Var).a);
        x90 x90Var = (x90) k13Var;
        yv7Var.a(c, x90Var.b);
        yv7Var.g(d, x90Var.c);
    }
}
