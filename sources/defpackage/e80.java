package defpackage;
public final class e80 implements hv7 {
    public static final e80 a = new Object();
    public static final pc4 b = pc4.c("eventType");
    public static final pc4 c = pc4.c("sessionData");
    public static final pc4 d = pc4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        sea seaVar = (sea) obj;
        iv7 iv7Var = (iv7) obj2;
        seaVar.getClass();
        iv7Var.a(b, p64.SESSION_START);
        iv7Var.a(c, seaVar.a);
        iv7Var.a(d, seaVar.b);
    }
}
