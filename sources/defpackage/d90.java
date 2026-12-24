package defpackage;
public final class d90 implements m08 {
    public static final d90 a = new Object();
    public static final pe4 b = pe4.c("eventType");
    public static final pe4 c = pe4.c("sessionData");
    public static final pe4 d = pe4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        yka ykaVar = (yka) obj;
        n08 n08Var = (n08) obj2;
        ykaVar.getClass();
        n08Var.a(b, f84.SESSION_START);
        n08Var.a(c, ykaVar.a);
        n08Var.a(d, ykaVar.b);
    }
}
