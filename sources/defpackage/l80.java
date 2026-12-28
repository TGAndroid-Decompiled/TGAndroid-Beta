package defpackage;
public final class l80 implements mz7 {
    public static final l80 a = new Object();
    public static final kf4 b = kf4.c("processName");
    public static final kf4 c = kf4.c("pid");
    public static final kf4 d = kf4.c("importance");
    public static final kf4 e = kf4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((fb0) m13Var).a);
        fb0 fb0Var = (fb0) m13Var;
        nz7Var.e(c, fb0Var.b);
        nz7Var.e(d, fb0Var.c);
        nz7Var.d(e, fb0Var.d);
    }
}
