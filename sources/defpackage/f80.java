package defpackage;
public final class f80 implements lw7 {
    public static final f80 a = new Object();
    public static final hd4 b = hd4.c("pc");
    public static final hd4 c = hd4.c("symbol");
    public static final hd4 d = hd4.c("file");
    public static final hd4 e = hd4.c("offset");
    public static final hd4 f = hd4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        vz2 vz2Var = (vz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((za0) vz2Var).a);
        za0 za0Var = (za0) vz2Var;
        mw7Var.a(c, za0Var.b);
        mw7Var.a(d, za0Var.c);
        mw7Var.g(e, za0Var.d);
        mw7Var.e(f, za0Var.e);
    }
}
