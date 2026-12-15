package defpackage;
public final class d90 implements fz7 {
    public static final d90 a = new Object();
    public static final re4 b = re4.c("eventType");
    public static final re4 c = re4.c("sessionData");
    public static final re4 d = re4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        zia ziaVar = (zia) obj;
        gz7 gz7Var = (gz7) obj2;
        ziaVar.getClass();
        gz7Var.a(b, h84.SESSION_START);
        gz7Var.a(c, ziaVar.a);
        gz7Var.a(d, ziaVar.b);
    }
}
