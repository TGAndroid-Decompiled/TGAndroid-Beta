package defpackage;
public final class u80 implements et7 {
    public static final u80 a = new Object();
    public static final vb4 b = vb4.c("eventType");
    public static final vb4 c = vb4.c("sessionData");
    public static final vb4 d = vb4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        nca ncaVar = (nca) obj;
        ft7 ft7Var = (ft7) obj2;
        ncaVar.getClass();
        ft7Var.a(b, n64.SESSION_START);
        ft7Var.a(c, ncaVar.a);
        ft7Var.a(d, ncaVar.b);
    }
}
