package defpackage;
public final class v70 implements cu7 {
    public static final v70 a = new Object();
    public static final ub4 b = ub4.c("sessionId");
    public static final ub4 c = ub4.c("firstSessionId");
    public static final ub4 d = ub4.c("sessionIndex");
    public static final ub4 e = ub4.c("eventTimestampUs");
    public static final ub4 f = ub4.c("dataCollectionStatus");
    public static final ub4 g = ub4.c("firebaseInstallationId");
    public static final ub4 h = ub4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        tda tdaVar = (tda) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, tdaVar.a);
        du7Var.a(c, tdaVar.b);
        du7Var.e(d, tdaVar.c);
        du7Var.g(e, tdaVar.d);
        du7Var.a(f, tdaVar.e);
        du7Var.a(g, tdaVar.f);
        du7Var.a(h, tdaVar.g);
    }
}
