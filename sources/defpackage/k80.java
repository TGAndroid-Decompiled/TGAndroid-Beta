package defpackage;
public final class k80 implements mz7 {
    public static final k80 a = new Object();
    public static final kf4 b = kf4.c("pc");
    public static final kf4 c = kf4.c("symbol");
    public static final kf4 d = kf4.c("file");
    public static final kf4 e = kf4.c("offset");
    public static final kf4 f = kf4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        j13 j13Var = (j13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((eb0) j13Var).a);
        eb0 eb0Var = (eb0) j13Var;
        nz7Var.a(c, eb0Var.b);
        nz7Var.a(d, eb0Var.c);
        nz7Var.g(e, eb0Var.d);
        nz7Var.e(f, eb0Var.e);
    }
}
