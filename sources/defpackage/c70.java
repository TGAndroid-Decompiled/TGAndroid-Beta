package defpackage;
public final class c70 implements wv7 {
    public static final c70 a = new Object();
    public static final kd4 b = kd4.c("type");
    public static final kd4 c = kd4.c("reason");
    public static final kd4 d = kd4.c("frames");
    public static final kd4 e = kd4.c("causedBy");
    public static final kd4 f = kd4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        xv7Var.a(c, v90Var.b);
        xv7Var.a(d, v90Var.c);
        xv7Var.a(e, v90Var.d);
        xv7Var.e(f, v90Var.e);
    }
}
