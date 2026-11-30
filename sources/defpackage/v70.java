package defpackage;
public final class v70 implements us7 {
    public static final v70 a = new Object();
    public static final ob4 b = ob4.c("sessionId");
    public static final ob4 c = ob4.c("firstSessionId");
    public static final ob4 d = ob4.c("sessionIndex");
    public static final ob4 e = ob4.c("eventTimestampUs");
    public static final ob4 f = ob4.c("dataCollectionStatus");
    public static final ob4 g = ob4.c("firebaseInstallationId");
    public static final ob4 h = ob4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        nca ncaVar = (nca) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ncaVar.a);
        vs7Var.a(c, ncaVar.b);
        vs7Var.e(d, ncaVar.c);
        vs7Var.g(e, ncaVar.d);
        vs7Var.a(f, ncaVar.e);
        vs7Var.a(g, ncaVar.f);
        vs7Var.a(h, ncaVar.g);
    }
}
