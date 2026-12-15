package defpackage;
public final class k70 implements gz7 {
    public static final k70 a = new Object();
    public static final se4 b = se4.c("generator");
    public static final se4 c = se4.c("identifier");
    public static final se4 d = se4.c("appQualitySessionId");
    public static final se4 e = se4.c("startedAt");
    public static final se4 f = se4.c("endedAt");
    public static final se4 g = se4.c("crashed");
    public static final se4 h = se4.c("app");
    public static final se4 i = se4.c("user");
    public static final se4 j = se4.c("os");
    public static final se4 k = se4.c("device");
    public static final se4 l = se4.c("events");
    public static final se4 m = se4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        r23 r23Var = (r23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((w90) r23Var).a);
        w90 w90Var = (w90) r23Var;
        hz7Var.a(c, w90Var.b.getBytes(s23.a));
        hz7Var.a(d, w90Var.c);
        hz7Var.g(e, w90Var.d);
        hz7Var.a(f, w90Var.e);
        hz7Var.d(g, w90Var.f);
        hz7Var.a(h, w90Var.g);
        hz7Var.a(i, w90Var.h);
        hz7Var.a(j, w90Var.i);
        hz7Var.a(k, w90Var.j);
        hz7Var.a(l, w90Var.k);
        hz7Var.e(m, w90Var.l);
    }
}
