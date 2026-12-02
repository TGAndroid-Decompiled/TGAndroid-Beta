package defpackage;
public final class c70 implements xv7 {
    public static final c70 a = new Object();
    public static final ld4 b = ld4.c("type");
    public static final ld4 c = ld4.c("reason");
    public static final ld4 d = ld4.c("frames");
    public static final ld4 e = ld4.c("causedBy");
    public static final ld4 f = ld4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        yv7Var.a(c, v90Var.b);
        yv7Var.a(d, v90Var.c);
        yv7Var.a(e, v90Var.d);
        yv7Var.e(f, v90Var.e);
    }
}
