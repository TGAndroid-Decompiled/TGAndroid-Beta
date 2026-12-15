package defpackage;
public final class e90 implements iz7 {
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
        ija ijaVar = (ija) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ijaVar.a);
        jz7Var.a(c, ijaVar.b);
        jz7Var.e(d, ijaVar.c);
        jz7Var.g(e, ijaVar.d);
        jz7Var.a(f, ijaVar.e);
        jz7Var.a(g, ijaVar.f);
        jz7Var.a(h, ijaVar.g);
    }
}
