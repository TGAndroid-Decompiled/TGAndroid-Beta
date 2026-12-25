package defpackage;
public final class oa0 implements k68 {
    public static final oa0 a = new Object();
    public static final hj4 b = hj4.c("eventType");
    public static final hj4 c = hj4.c("sessionData");
    public static final hj4 d = hj4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        qra qraVar = (qra) obj;
        l68 l68Var = (l68) obj2;
        qraVar.getClass();
        l68Var.a(b, jc4.SESSION_START);
        l68Var.a(c, qraVar.a);
        l68Var.a(d, qraVar.b);
    }
}
