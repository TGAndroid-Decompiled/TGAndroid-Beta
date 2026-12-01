package defpackage;
public final class f80 implements hv7 {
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
        yea yeaVar = (yea) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, yeaVar.a);
        iv7Var.a(c, yeaVar.b);
        iv7Var.e(d, yeaVar.c);
        iv7Var.g(e, yeaVar.d);
        iv7Var.a(f, yeaVar.e);
        iv7Var.a(g, yeaVar.f);
        iv7Var.a(h, yeaVar.g);
    }
}
