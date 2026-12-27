package defpackage;
public final class s80 implements t68 {
    public static final s80 a = new Object();
    public static final cj4 b = cj4.c("arch");
    public static final cj4 c = cj4.c("model");
    public static final cj4 d = cj4.c("cores");
    public static final cj4 e = cj4.c("ram");
    public static final cj4 f = cj4.c("diskSpace");
    public static final cj4 g = cj4.c("simulator");
    public static final cj4 h = cj4.c("state");
    public static final cj4 i = cj4.c("manufacturer");
    public static final cj4 j = cj4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        a43 a43Var = (a43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.e(b, ((jb0) a43Var).a);
        jb0 jb0Var = (jb0) a43Var;
        u68Var.a(c, jb0Var.b);
        u68Var.e(d, jb0Var.c);
        u68Var.g(e, jb0Var.d);
        u68Var.g(f, jb0Var.e);
        u68Var.d(g, jb0Var.f);
        u68Var.e(h, jb0Var.g);
        u68Var.a(i, jb0Var.h);
        u68Var.a(j, jb0Var.i);
    }
}
