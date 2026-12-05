package defpackage;
public final class s80 implements gx7 {
    public static final s80 a = new Object();
    public static final ud4 b = ud4.c("eventType");
    public static final ud4 c = ud4.c("sessionData");
    public static final ud4 d = ud4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        oga ogaVar = (oga) obj;
        hx7 hx7Var = (hx7) obj2;
        ogaVar.getClass();
        hx7Var.a(b, k74.SESSION_START);
        hx7Var.a(c, ogaVar.a);
        hx7Var.a(d, ogaVar.b);
    }
}
