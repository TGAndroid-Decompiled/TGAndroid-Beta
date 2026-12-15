package defpackage;
public final class t70 implements gz7 {
    public static final t70 a = new Object();
    public static final se4 b = se4.c("batteryLevel");
    public static final se4 c = se4.c("batteryVelocity");
    public static final se4 d = se4.c("proximityOn");
    public static final se4 e = se4.c("orientation");
    public static final se4 f = se4.c("ramUsed");
    public static final se4 g = se4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        j23 j23Var = (j23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((oa0) j23Var).a);
        oa0 oa0Var = (oa0) j23Var;
        hz7Var.e(c, oa0Var.b);
        hz7Var.d(d, oa0Var.c);
        hz7Var.e(e, oa0Var.d);
        hz7Var.g(f, oa0Var.e);
        hz7Var.g(g, oa0Var.f);
    }
}
