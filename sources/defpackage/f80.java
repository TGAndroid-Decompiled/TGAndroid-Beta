package defpackage;
public final class f80 implements dv7 {
    public static final f80 a = new Object();
    public static final pc4 b = pc4.c("sessionId");
    public static final pc4 c = pc4.c("firstSessionId");
    public static final pc4 d = pc4.c("sessionIndex");
    public static final pc4 e = pc4.c("eventTimestampUs");
    public static final pc4 f = pc4.c("dataCollectionStatus");
    public static final pc4 g = pc4.c("firebaseInstallationId");
    public static final pc4 h = pc4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        uea ueaVar = (uea) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ueaVar.a);
        ev7Var.a(c, ueaVar.b);
        ev7Var.e(d, ueaVar.c);
        ev7Var.g(e, ueaVar.d);
        ev7Var.a(f, ueaVar.e);
        ev7Var.a(g, ueaVar.f);
        ev7Var.a(h, ueaVar.g);
    }
}
