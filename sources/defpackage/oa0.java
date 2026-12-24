package defpackage;
public final class oa0 implements y68 {
    public static final oa0 a = new Object();
    public static final jj4 b = jj4.c("eventType");
    public static final jj4 c = jj4.c("sessionData");
    public static final jj4 d = jj4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        qsa qsaVar = (qsa) obj;
        z68 z68Var = (z68) obj2;
        qsaVar.getClass();
        z68Var.a(b, lc4.SESSION_START);
        z68Var.a(c, qsaVar.a);
        z68Var.a(d, qsaVar.b);
    }
}
