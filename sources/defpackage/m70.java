package defpackage;
public final class m70 implements nx7 {
    public static final m70 a = new Object();
    public static final yd4 b = yd4.c("processName");
    public static final yd4 c = yd4.c("pid");
    public static final yd4 d = yd4.c("importance");
    public static final yd4 e = yd4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((ga0) s13Var).a);
        ga0 ga0Var = (ga0) s13Var;
        ox7Var.e(c, ga0Var.b);
        ox7Var.e(d, ga0Var.c);
        ox7Var.d(e, ga0Var.d);
    }
}
