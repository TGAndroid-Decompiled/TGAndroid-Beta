package defpackage;
public final class j70 implements fz7 {
    public static final j70 a = new Object();
    public static final re4 b = re4.c("arch");
    public static final re4 c = re4.c("model");
    public static final re4 d = re4.c("cores");
    public static final re4 e = re4.c("ram");
    public static final re4 f = re4.c("diskSpace");
    public static final re4 g = re4.c("simulator");
    public static final re4 h = re4.c("state");
    public static final re4 i = re4.c("manufacturer");
    public static final re4 j = re4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        a23 a23Var = (a23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.e(b, ((aa0) a23Var).a);
        aa0 aa0Var = (aa0) a23Var;
        gz7Var.a(c, aa0Var.b);
        gz7Var.e(d, aa0Var.c);
        gz7Var.g(e, aa0Var.d);
        gz7Var.g(f, aa0Var.e);
        gz7Var.d(g, aa0Var.f);
        gz7Var.e(h, aa0Var.g);
        gz7Var.a(i, aa0Var.h);
        gz7Var.a(j, aa0Var.i);
    }
}
