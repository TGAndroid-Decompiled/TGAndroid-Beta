package defpackage;
public final class s70 implements sy7 {
    public static final s70 a = new Object();
    public static final ce4 b = ce4.c("batteryLevel");
    public static final ce4 c = ce4.c("batteryVelocity");
    public static final ce4 d = ce4.c("proximityOn");
    public static final ce4 e = ce4.c("orientation");
    public static final ce4 f = ce4.c("ramUsed");
    public static final ce4 g = ce4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((na0) z13Var).a);
        na0 na0Var = (na0) z13Var;
        ty7Var.e(c, na0Var.b);
        ty7Var.d(d, na0Var.c);
        ty7Var.e(e, na0Var.d);
        ty7Var.g(f, na0Var.e);
        ty7Var.g(g, na0Var.f);
    }
}
