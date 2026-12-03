package defpackage;
public final class s80 implements wv7 {
    public static final s80 a = new Object();
    public static final kd4 b = kd4.c("sessionId");
    public static final kd4 c = kd4.c("firstSessionId");
    public static final kd4 d = kd4.c("sessionIndex");
    public static final kd4 e = kd4.c("eventTimestampUs");
    public static final kd4 f = kd4.c("dataCollectionStatus");
    public static final kd4 g = kd4.c("firebaseInstallationId");
    public static final kd4 h = kd4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        mfa mfaVar = (mfa) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, mfaVar.a);
        xv7Var.a(c, mfaVar.b);
        xv7Var.e(d, mfaVar.c);
        xv7Var.g(e, mfaVar.d);
        xv7Var.a(f, mfaVar.e);
        xv7Var.a(g, mfaVar.f);
        xv7Var.a(h, mfaVar.g);
    }
}
