package defpackage;
public final class h70 implements xv7 {
    public static final h70 a = new Object();
    public static final ld4 b = ld4.c("processName");
    public static final ld4 c = ld4.c("pid");
    public static final ld4 d = ld4.c("importance");
    public static final ld4 e = ld4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        o13 o13Var = (o13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((ba0) o13Var).a);
        ba0 ba0Var = (ba0) o13Var;
        yv7Var.e(c, ba0Var.b);
        yv7Var.e(d, ba0Var.c);
        yv7Var.d(e, ba0Var.d);
    }
}
