package defpackage;
public final class na0 implements t68 {
    public static final na0 a = new Object();
    public static final cj4 b = cj4.c("sessionId");
    public static final cj4 c = cj4.c("firstSessionId");
    public static final cj4 d = cj4.c("sessionIndex");
    public static final cj4 e = cj4.c("eventTimestampUs");
    public static final cj4 f = cj4.c("dataCollectionStatus");
    public static final cj4 g = cj4.c("firebaseInstallationId");
    public static final cj4 h = cj4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        osa osaVar = (osa) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, osaVar.a);
        u68Var.a(c, osaVar.b);
        u68Var.e(d, osaVar.c);
        u68Var.g(e, osaVar.d);
        u68Var.a(f, osaVar.e);
        u68Var.a(g, osaVar.f);
        u68Var.a(h, osaVar.g);
    }
}
