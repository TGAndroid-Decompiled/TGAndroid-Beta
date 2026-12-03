package defpackage;
public final class s80 implements xv7 {
    public static final s80 a = new Object();
    public static final ld4 b = ld4.c("eventType");
    public static final ld4 c = ld4.c("sessionData");
    public static final ld4 d = ld4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        hfa hfaVar = (hfa) obj;
        yv7 yv7Var = (yv7) obj2;
        hfaVar.getClass();
        yv7Var.a(b, l74.SESSION_START);
        yv7Var.a(c, hfaVar.a);
        yv7Var.a(d, hfaVar.b);
    }
}
