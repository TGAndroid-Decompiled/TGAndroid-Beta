package defpackage;
public final class d70 implements xv7 {
    public static final d70 a = new Object();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("code");
    public static final ld4 d = ld4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((w90) j13Var).a);
        w90 w90Var = (w90) j13Var;
        yv7Var.a(c, w90Var.b);
        yv7Var.g(d, w90Var.c);
    }
}
