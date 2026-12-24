package defpackage;
public final class m70 implements m08 {
    public static final m70 a = new Object();
    public static final pe4 b = pe4.c("baseAddress");
    public static final pe4 c = pe4.c("size");
    public static final pe4 d = pe4.c("name");
    public static final pe4 e = pe4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        z13 z13Var = (z13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ((ga0) z13Var).a);
        ga0 ga0Var = (ga0) z13Var;
        n08Var.g(c, ga0Var.b);
        n08Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        if (str != null) {
            bArr = str.getBytes(q23.a);
        } else {
            bArr = null;
        }
        n08Var.a(e, bArr);
    }
}
