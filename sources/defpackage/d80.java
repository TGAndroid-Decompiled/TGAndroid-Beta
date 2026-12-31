package defpackage;
public final class d80 implements lw7 {
    public static final d80 a = new Object();
    public static final hd4 b = hd4.c("name");
    public static final hd4 c = hd4.c("code");
    public static final hd4 d = hd4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        uz2 uz2Var = (uz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((wa0) uz2Var).a);
        wa0 wa0Var = (wa0) uz2Var;
        mw7Var.a(c, wa0Var.b);
        mw7Var.g(d, wa0Var.c);
    }
}
