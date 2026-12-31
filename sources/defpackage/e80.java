package defpackage;
public final class e80 implements lw7 {
    public static final e80 a = new Object();
    public static final hd4 b = hd4.c("name");
    public static final hd4 c = hd4.c("importance");
    public static final hd4 d = hd4.c("frames");

    @Override
    public final void a(Object obj, Object obj2) {
        wz2 wz2Var = (wz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((xa0) wz2Var).a);
        xa0 xa0Var = (xa0) wz2Var;
        mw7Var.e(c, xa0Var.b);
        mw7Var.a(d, xa0Var.c);
    }
}
