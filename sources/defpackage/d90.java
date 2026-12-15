package defpackage;
public final class d90 implements iz7 {
    public static final d90 a = new Object();
    public static final se4 b = se4.c("eventType");
    public static final se4 c = se4.c("sessionData");
    public static final se4 d = se4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        cja cjaVar = (cja) obj;
        jz7 jz7Var = (jz7) obj2;
        cjaVar.getClass();
        jz7Var.a(b, i84.SESSION_START);
        jz7Var.a(c, cjaVar.a);
        jz7Var.a(d, cjaVar.b);
    }
}
