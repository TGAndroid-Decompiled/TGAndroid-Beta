package defpackage;
public final class rwe implements m08 {
    public static final rwe a = new Object();
    public static final pe4 b = new pe4("imageFormat", o40.o(m0c.p(m1e.class, new gzd(1))));
    public static final pe4 c = new pe4("originalImageSize", o40.o(m0c.p(m1e.class, new gzd(2))));
    public static final pe4 d = new pe4("compressedImageSize", o40.o(m0c.p(m1e.class, new gzd(3))));
    public static final pe4 e = new pe4("isOdmlImage", o40.o(m0c.p(m1e.class, new gzd(4))));

    @Override
    public final void a(Object obj, Object obj2) {
        tmf tmfVar = (tmf) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, tmfVar.a);
        n08Var.a(c, tmfVar.b);
        n08Var.a(d, null);
        n08Var.a(e, null);
    }
}
