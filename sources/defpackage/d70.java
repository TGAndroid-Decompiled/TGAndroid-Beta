package defpackage;
public final class d70 implements xv7 {
    public static final d70 a = new Object();
    public static final ld4 b = ld4.c("type");
    public static final ld4 c = ld4.c("reason");
    public static final ld4 d = ld4.c("frames");
    public static final ld4 e = ld4.c("causedBy");
    public static final ld4 f = ld4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((w90) j13Var).a);
        w90 w90Var = (w90) j13Var;
        yv7Var.a(c, w90Var.b);
        yv7Var.a(d, w90Var.c);
        yv7Var.a(e, w90Var.d);
        yv7Var.e(f, w90Var.e);
    }
}
