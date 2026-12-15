package defpackage;
public final class e90 implements cz7 {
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
        cja cjaVar = (cja) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, cjaVar.a);
        dz7Var.a(c, cjaVar.b);
        dz7Var.e(d, cjaVar.c);
        dz7Var.g(e, cjaVar.d);
        dz7Var.a(f, cjaVar.e);
        dz7Var.a(g, cjaVar.f);
        dz7Var.a(h, cjaVar.g);
    }
}
