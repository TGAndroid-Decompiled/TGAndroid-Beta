package defpackage;
public final class s90 implements lw7 {
    public static final s90 a = new Object();
    public static final hd4 b = hd4.c("sessionId");
    public static final hd4 c = hd4.c("firstSessionId");
    public static final hd4 d = hd4.c("sessionIndex");
    public static final hd4 e = hd4.c("eventTimestampUs");
    public static final hd4 f = hd4.c("dataCollectionStatus");
    public static final hd4 g = hd4.c("firebaseInstallationId");
    public static final hd4 h = hd4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        sda sdaVar = (sda) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, sdaVar.a);
        mw7Var.a(c, sdaVar.b);
        mw7Var.e(d, sdaVar.c);
        mw7Var.g(e, sdaVar.d);
        mw7Var.a(f, sdaVar.e);
        mw7Var.a(g, sdaVar.f);
        mw7Var.a(h, sdaVar.g);
    }
}
