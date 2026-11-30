package defpackage;
public final class u70 implements cu7 {
    public static final u70 a = new Object();
    public static final ub4 b = ub4.c("eventType");
    public static final ub4 c = ub4.c("sessionData");
    public static final ub4 d = ub4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        nda ndaVar = (nda) obj;
        du7 du7Var = (du7) obj2;
        ndaVar.getClass();
        du7Var.a(b, u54.SESSION_START);
        du7Var.a(c, ndaVar.a);
        du7Var.a(d, ndaVar.b);
    }
}
