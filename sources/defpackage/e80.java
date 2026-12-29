package defpackage;
public final class e80 implements s08 {
    public static final e80 a = new Object();
    public static final lf4 b = lf4.c("execution");
    public static final lf4 c = lf4.c("customAttributes");
    public static final lf4 d = lf4.c("internalKeys");
    public static final lf4 e = lf4.c("background");
    public static final lf4 f = lf4.c("currentProcessDetails");
    public static final lf4 g = lf4.c("appProcessDetails");
    public static final lf4 h = lf4.c("uiOrientation");

    @Override
    public final void a(Object obj, Object obj2) {
        o13 o13Var = (o13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((xa0) o13Var).a);
        xa0 xa0Var = (xa0) o13Var;
        t08Var.a(c, xa0Var.b);
        t08Var.a(d, xa0Var.c);
        t08Var.a(e, xa0Var.d);
        t08Var.a(f, xa0Var.e);
        t08Var.a(g, xa0Var.f);
        t08Var.e(h, xa0Var.g);
    }
}
