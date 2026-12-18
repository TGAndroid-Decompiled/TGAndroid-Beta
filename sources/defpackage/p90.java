package defpackage;
public final class p90 implements j58 {
    public static final p90 a = new Object();
    public static final fi4 b = fi4.c("sessionId");
    public static final fi4 c = fi4.c("firstSessionId");
    public static final fi4 d = fi4.c("sessionIndex");
    public static final fi4 e = fi4.c("eventTimestampUs");
    public static final fi4 f = fi4.c("dataCollectionStatus");
    public static final fi4 g = fi4.c("firebaseInstallationId");
    public static final fi4 h = fi4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        fra fraVar = (fra) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, fraVar.a);
        k58Var.a(c, fraVar.b);
        k58Var.e(d, fraVar.c);
        k58Var.g(e, fraVar.d);
        k58Var.a(f, fraVar.e);
        k58Var.a(g, fraVar.f);
        k58Var.a(h, fraVar.g);
    }
}
