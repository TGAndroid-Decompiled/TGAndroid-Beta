package defpackage;
public final class e90 implements gz7 {
    public static final e90 a = new Object();
    public static final se4 b = se4.c("sessionId");
    public static final se4 c = se4.c("firstSessionId");
    public static final se4 d = se4.c("sessionIndex");
    public static final se4 e = se4.c("eventTimestampUs");
    public static final se4 f = se4.c("dataCollectionStatus");
    public static final se4 g = se4.c("firebaseInstallationId");
    public static final se4 h = se4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        gja gjaVar = (gja) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, gjaVar.a);
        hz7Var.a(c, gjaVar.b);
        hz7Var.e(d, gjaVar.c);
        hz7Var.g(e, gjaVar.d);
        hz7Var.a(f, gjaVar.e);
        hz7Var.a(g, gjaVar.f);
        hz7Var.a(h, gjaVar.g);
    }
}
