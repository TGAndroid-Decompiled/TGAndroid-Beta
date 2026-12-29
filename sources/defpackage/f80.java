package defpackage;
public final class f80 implements s08 {
    public static final f80 a = new Object();
    public static final lf4 b = lf4.c("baseAddress");
    public static final lf4 c = lf4.c("size");
    public static final lf4 d = lf4.c("name");
    public static final lf4 e = lf4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        h13 h13Var = (h13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ((za0) h13Var).a);
        za0 za0Var = (za0) h13Var;
        t08Var.g(c, za0Var.b);
        t08Var.a(d, za0Var.c);
        String str = za0Var.d;
        if (str != null) {
            bArr = str.getBytes(y13.a);
        } else {
            bArr = null;
        }
        t08Var.a(e, bArr);
    }
}
