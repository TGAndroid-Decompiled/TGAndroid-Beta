package defpackage;
public final class d70 implements wv7 {
    public static final d70 a = new Object();
    public static final kd4 b = kd4.c("name");
    public static final kd4 c = kd4.c("code");
    public static final kd4 d = kd4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((w90) j13Var).a);
        w90 w90Var = (w90) j13Var;
        xv7Var.a(c, w90Var.b);
        xv7Var.g(d, w90Var.c);
    }
}
