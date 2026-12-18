package defpackage;
public final class o90 implements j58 {
    public static final o90 a = new Object();
    public static final fi4 b = fi4.c("eventType");
    public static final fi4 c = fi4.c("sessionData");
    public static final fi4 d = fi4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        zqa zqaVar = (zqa) obj;
        k58 k58Var = (k58) obj2;
        zqaVar.getClass();
        k58Var.a(b, fb4.SESSION_START);
        k58Var.a(c, zqaVar.a);
        k58Var.a(d, zqaVar.b);
    }
}
