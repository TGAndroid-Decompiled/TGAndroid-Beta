package defpackage;
public final class g70 implements nx7 {
    public static final g70 a = new Object();
    public static final yd4 b = yd4.c("baseAddress");
    public static final yd4 c = yd4.c("size");
    public static final yd4 d = yd4.c("name");
    public static final yd4 e = yd4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        m13 m13Var = (m13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, ((aa0) m13Var).a);
        aa0 aa0Var = (aa0) m13Var;
        ox7Var.g(c, aa0Var.b);
        ox7Var.a(d, aa0Var.c);
        String str = aa0Var.d;
        if (str != null) {
            bArr = str.getBytes(d23.a);
        } else {
            bArr = null;
        }
        ox7Var.a(e, bArr);
    }
}
