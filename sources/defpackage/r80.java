package defpackage;
public final class r80 implements wv7 {
    public static final r80 a = new Object();
    public static final kd4 b = kd4.c("eventType");
    public static final kd4 c = kd4.c("sessionData");
    public static final kd4 d = kd4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        gfa gfaVar = (gfa) obj;
        xv7 xv7Var = (xv7) obj2;
        gfaVar.getClass();
        xv7Var.a(b, k74.SESSION_START);
        xv7Var.a(c, gfaVar.a);
        xv7Var.a(d, gfaVar.b);
    }
}
