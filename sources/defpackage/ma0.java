package defpackage;
public final class ma0 implements t68 {
    public static final ma0 a = new Object();
    public static final cj4 b = cj4.c("eventType");
    public static final cj4 c = cj4.c("sessionData");
    public static final cj4 d = cj4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        isa isaVar = (isa) obj;
        u68 u68Var = (u68) obj2;
        isaVar.getClass();
        u68Var.a(b, ec4.SESSION_START);
        u68Var.a(c, isaVar.a);
        u68Var.a(d, isaVar.b);
    }
}
