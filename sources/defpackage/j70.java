package defpackage;
public final class j70 implements gz7 {
    public static final j70 a = new Object();
    public static final se4 b = se4.c("arch");
    public static final se4 c = se4.c("model");
    public static final se4 d = se4.c("cores");
    public static final se4 e = se4.c("ram");
    public static final se4 f = se4.c("diskSpace");
    public static final se4 g = se4.c("simulator");
    public static final se4 h = se4.c("state");
    public static final se4 i = se4.c("manufacturer");
    public static final se4 j = se4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        a23 a23Var = (a23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.e(b, ((aa0) a23Var).a);
        aa0 aa0Var = (aa0) a23Var;
        hz7Var.a(c, aa0Var.b);
        hz7Var.e(d, aa0Var.c);
        hz7Var.g(e, aa0Var.d);
        hz7Var.g(f, aa0Var.e);
        hz7Var.d(g, aa0Var.f);
        hz7Var.e(h, aa0Var.g);
        hz7Var.a(i, aa0Var.h);
        hz7Var.a(j, aa0Var.i);
    }
}
