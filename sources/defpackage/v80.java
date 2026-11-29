package defpackage;
public final class v80 implements et7 {
    public static final v80 a = new Object();
    public static final vb4 b = vb4.c("sessionId");
    public static final vb4 c = vb4.c("firstSessionId");
    public static final vb4 d = vb4.c("sessionIndex");
    public static final vb4 e = vb4.c("eventTimestampUs");
    public static final vb4 f = vb4.c("dataCollectionStatus");
    public static final vb4 g = vb4.c("firebaseInstallationId");
    public static final vb4 h = vb4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        tca tcaVar = (tca) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, tcaVar.a);
        ft7Var.a(c, tcaVar.b);
        ft7Var.e(d, tcaVar.c);
        ft7Var.g(e, tcaVar.d);
        ft7Var.a(f, tcaVar.e);
        ft7Var.a(g, tcaVar.f);
        ft7Var.a(h, tcaVar.g);
    }
}
