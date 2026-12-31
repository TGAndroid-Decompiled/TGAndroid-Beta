package defpackage;
public final class i80 implements lw7 {
    public static final i80 a = new Object();
    public static final hd4 b = hd4.c("timestamp");
    public static final hd4 c = hd4.c("type");
    public static final hd4 d = hd4.c("app");
    public static final hd4 e = hd4.c("device");
    public static final hd4 f = hd4.c("log");
    public static final hd4 g = hd4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        f03 f03Var = (f03) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((qa0) f03Var).a);
        qa0 qa0Var = (qa0) f03Var;
        mw7Var.a(c, qa0Var.b);
        mw7Var.a(d, qa0Var.c);
        mw7Var.a(e, qa0Var.d);
        mw7Var.a(f, qa0Var.e);
        mw7Var.a(g, qa0Var.f);
    }
}
