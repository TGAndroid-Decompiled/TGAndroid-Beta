package defpackage;
public final class s70 implements iz7 {
    public static final s70 a = new Object();
    public static final se4 b = se4.c("processName");
    public static final se4 c = se4.c("pid");
    public static final se4 d = se4.c("importance");
    public static final se4 e = se4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((ma0) h23Var).a);
        ma0 ma0Var = (ma0) h23Var;
        jz7Var.e(c, ma0Var.b);
        jz7Var.e(d, ma0Var.c);
        jz7Var.d(e, ma0Var.d);
    }
}
