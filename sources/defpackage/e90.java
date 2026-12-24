package defpackage;
public final class e90 implements m08 {
    public static final e90 a = new Object();
    public static final pe4 b = pe4.c("sessionId");
    public static final pe4 c = pe4.c("firstSessionId");
    public static final pe4 d = pe4.c("sessionIndex");
    public static final pe4 e = pe4.c("eventTimestampUs");
    public static final pe4 f = pe4.c("dataCollectionStatus");
    public static final pe4 g = pe4.c("firebaseInstallationId");
    public static final pe4 h = pe4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        ela elaVar = (ela) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, elaVar.a);
        n08Var.a(c, elaVar.b);
        n08Var.e(d, elaVar.c);
        n08Var.g(e, elaVar.d);
        n08Var.a(f, elaVar.e);
        n08Var.a(g, elaVar.f);
        n08Var.a(h, elaVar.g);
    }
}
