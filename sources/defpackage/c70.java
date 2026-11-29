package defpackage;
public final class c70 implements et7 {
    public static final c70 a = new Object();
    public static final vb4 b = vb4.c("execution");
    public static final vb4 c = vb4.c("customAttributes");
    public static final vb4 d = vb4.c("internalKeys");
    public static final vb4 e = vb4.c("background");
    public static final vb4 f = vb4.c("currentProcessDetails");
    public static final vb4 g = vb4.c("appProcessDetails");
    public static final vb4 h = vb4.c("uiOrientation");

    @Override
    public final void a(Object obj, Object obj2) {
        x03 x03Var = (x03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((v90) x03Var).a);
        v90 v90Var = (v90) x03Var;
        ft7Var.a(c, v90Var.b);
        ft7Var.a(d, v90Var.c);
        ft7Var.a(e, v90Var.d);
        ft7Var.a(f, v90Var.e);
        ft7Var.a(g, v90Var.f);
        ft7Var.e(h, v90Var.g);
    }
}
