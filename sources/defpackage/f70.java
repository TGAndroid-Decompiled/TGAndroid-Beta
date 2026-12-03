package defpackage;
public final class f70 implements xv7 {
    public static final f70 a = new Object();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("importance");
    public static final ld4 d = ld4.c("frames");

    @Override
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((y90) m13Var).a);
        y90 y90Var = (y90) m13Var;
        yv7Var.e(c, y90Var.b);
        yv7Var.a(d, y90Var.c);
    }
}
