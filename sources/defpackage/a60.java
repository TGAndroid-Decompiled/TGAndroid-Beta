package defpackage;
public final class a60 implements us7 {
    public static final a60 a = new Object();
    public static final ob4 b = ob4.c("arch");
    public static final ob4 c = ob4.c("model");
    public static final ob4 d = ob4.c("cores");
    public static final ob4 e = ob4.c("ram");
    public static final ob4 f = ob4.c("diskSpace");
    public static final ob4 g = ob4.c("simulator");
    public static final ob4 h = ob4.c("state");
    public static final ob4 i = ob4.c("manufacturer");
    public static final ob4 j = ob4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        tz2 tz2Var = (tz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.e(b, ((r80) tz2Var).a);
        r80 r80Var = (r80) tz2Var;
        vs7Var.a(c, r80Var.b);
        vs7Var.e(d, r80Var.c);
        vs7Var.g(e, r80Var.d);
        vs7Var.g(f, r80Var.e);
        vs7Var.d(g, r80Var.f);
        vs7Var.e(h, r80Var.g);
        vs7Var.a(i, r80Var.h);
        vs7Var.a(j, r80Var.i);
    }
}
