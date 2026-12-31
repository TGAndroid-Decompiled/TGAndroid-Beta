package defpackage;
public final class k80 implements lw7 {
    public static final k80 a = new Object();
    public static final hd4 b = hd4.c("rolloutVariant");
    public static final hd4 c = hd4.c("parameterKey");
    public static final hd4 d = hd4.c("parameterValue");
    public static final hd4 e = hd4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        d03 d03Var = (d03) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((fb0) d03Var).a);
        fb0 fb0Var = (fb0) d03Var;
        mw7Var.a(c, fb0Var.b);
        mw7Var.a(d, fb0Var.c);
        mw7Var.g(e, fb0Var.d);
    }
}
