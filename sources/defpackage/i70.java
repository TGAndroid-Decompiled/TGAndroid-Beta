package defpackage;
public final class i70 implements sy7 {
    public static final i70 a = new Object();
    public static final ce4 b = ce4.c("arch");
    public static final ce4 c = ce4.c("model");
    public static final ce4 d = ce4.c("cores");
    public static final ce4 e = ce4.c("ram");
    public static final ce4 f = ce4.c("diskSpace");
    public static final ce4 g = ce4.c("simulator");
    public static final ce4 h = ce4.c("state");
    public static final ce4 i = ce4.c("manufacturer");
    public static final ce4 j = ce4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        q13 q13Var = (q13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.e(b, ((z90) q13Var).a);
        z90 z90Var = (z90) q13Var;
        ty7Var.a(c, z90Var.b);
        ty7Var.e(d, z90Var.c);
        ty7Var.g(e, z90Var.d);
        ty7Var.g(f, z90Var.e);
        ty7Var.d(g, z90Var.f);
        ty7Var.e(h, z90Var.g);
        ty7Var.a(i, z90Var.h);
        ty7Var.a(j, z90Var.i);
    }
}
