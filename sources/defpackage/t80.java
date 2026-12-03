package defpackage;
public final class t80 implements xv7 {
    public static final t80 a = new Object();
    public static final ld4 b = ld4.c("sessionId");
    public static final ld4 c = ld4.c("firstSessionId");
    public static final ld4 d = ld4.c("sessionIndex");
    public static final ld4 e = ld4.c("eventTimestampUs");
    public static final ld4 f = ld4.c("dataCollectionStatus");
    public static final ld4 g = ld4.c("firebaseInstallationId");
    public static final ld4 h = ld4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        nfa nfaVar = (nfa) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, nfaVar.a);
        yv7Var.a(c, nfaVar.b);
        yv7Var.e(d, nfaVar.c);
        yv7Var.g(e, nfaVar.d);
        yv7Var.a(f, nfaVar.e);
        yv7Var.a(g, nfaVar.f);
        yv7Var.a(h, nfaVar.g);
    }
}
