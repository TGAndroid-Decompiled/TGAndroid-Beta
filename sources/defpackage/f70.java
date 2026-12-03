package defpackage;
public final class f70 implements wv7 {
    public static final f70 a = new Object();
    public static final kd4 b = kd4.c("pc");
    public static final kd4 c = kd4.c("symbol");
    public static final kd4 d = kd4.c("file");
    public static final kd4 e = kd4.c("offset");
    public static final kd4 f = kd4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((z90) k13Var).a);
        z90 z90Var = (z90) k13Var;
        xv7Var.a(c, z90Var.b);
        xv7Var.a(d, z90Var.c);
        xv7Var.g(e, z90Var.d);
        xv7Var.e(f, z90Var.e);
    }
}
