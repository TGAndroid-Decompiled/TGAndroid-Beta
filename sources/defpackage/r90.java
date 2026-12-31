package defpackage;
public final class r90 implements lw7 {
    public static final r90 a = new Object();
    public static final hd4 b = hd4.c("eventType");
    public static final hd4 c = hd4.c("sessionData");
    public static final hd4 d = hd4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        mda mdaVar = (mda) obj;
        mw7 mw7Var = (mw7) obj2;
        mdaVar.getClass();
        mw7Var.a(b, p64.SESSION_START);
        mw7Var.a(c, mdaVar.a);
        mw7Var.a(d, mdaVar.b);
    }
}
