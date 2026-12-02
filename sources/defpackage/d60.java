package defpackage;
public final class d60 implements xv7 {
    public static final d60 a = new Object();
    public static final ld4 b = ld4.c("sdkVersion");
    public static final ld4 c = ld4.c("model");
    public static final ld4 d = ld4.c("hardware");
    public static final ld4 e = ld4.c("device");
    public static final ld4 f = ld4.c("product");
    public static final ld4 g = ld4.c("osBuild");
    public static final ld4 h = ld4.c("manufacturer");
    public static final ld4 i = ld4.c("fingerprint");
    public static final ld4 j = ld4.c("locale");
    public static final ld4 k = ld4.c("country");
    public static final ld4 l = ld4.c("mccMnc");
    public static final ld4 m = ld4.c("applicationBuild");

    @Override
    public final void a(Object obj, Object obj2) {
        jk jkVar = (jk) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((t80) jkVar).a);
        t80 t80Var = (t80) jkVar;
        yv7Var.a(c, t80Var.b);
        yv7Var.a(d, t80Var.c);
        yv7Var.a(e, t80Var.d);
        yv7Var.a(f, t80Var.e);
        yv7Var.a(g, t80Var.f);
        yv7Var.a(h, t80Var.g);
        yv7Var.a(i, t80Var.h);
        yv7Var.a(j, t80Var.i);
        yv7Var.a(k, t80Var.j);
        yv7Var.a(l, t80Var.k);
        yv7Var.a(m, t80Var.l);
    }
}
