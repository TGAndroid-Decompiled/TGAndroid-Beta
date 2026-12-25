package defpackage;
public final class u4f implements k68 {
    public static final u4f a = new Object();
    public static final hj4 b = new hj4("imageFormat", y50.o(u9e.h(o9e.class, new j7e(1))));
    public static final hj4 c = new hj4("originalImageSize", y50.o(u9e.h(o9e.class, new j7e(2))));
    public static final hj4 d = new hj4("compressedImageSize", y50.o(u9e.h(o9e.class, new j7e(3))));
    public static final hj4 e = new hj4("isOdmlImage", y50.o(u9e.h(o9e.class, new j7e(4))));

    @Override
    public final void a(Object obj, Object obj2) {
        uuf uufVar = (uuf) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, uufVar.a);
        l68Var.a(c, uufVar.b);
        l68Var.a(d, null);
        l68Var.a(e, null);
    }
}
