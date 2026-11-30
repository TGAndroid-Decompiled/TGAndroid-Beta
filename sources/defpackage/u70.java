package defpackage;
public final class u70 implements us7 {
    public static final u70 a = new Object();
    public static final ob4 b = ob4.c("eventType");
    public static final ob4 c = ob4.c("sessionData");
    public static final ob4 d = ob4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        hca hcaVar = (hca) obj;
        vs7 vs7Var = (vs7) obj2;
        hcaVar.getClass();
        vs7Var.a(b, s54.SESSION_START);
        vs7Var.a(c, hcaVar.a);
        vs7Var.a(d, hcaVar.b);
    }
}
