package defpackage;
public final class g80 implements lw7 {
    public static final g80 a = new Object();
    public static final hd4 b = hd4.c("processName");
    public static final hd4 c = hd4.c("pid");
    public static final hd4 d = hd4.c("importance");
    public static final hd4 e = hd4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        yz2 yz2Var = (yz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((ab0) yz2Var).a);
        ab0 ab0Var = (ab0) yz2Var;
        mw7Var.e(c, ab0Var.b);
        mw7Var.e(d, ab0Var.c);
        mw7Var.d(e, ab0Var.d);
    }
}
