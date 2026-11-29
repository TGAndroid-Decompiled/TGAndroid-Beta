package defpackage;
public final class d70 implements et7 {
    public static final d70 a = new Object();
    public static final vb4 b = vb4.c("baseAddress");
    public static final vb4 c = vb4.c("size");
    public static final vb4 d = vb4.c("name");
    public static final vb4 e = vb4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        q03 q03Var = (q03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, ((x90) q03Var).a);
        x90 x90Var = (x90) q03Var;
        ft7Var.g(c, x90Var.b);
        ft7Var.a(d, x90Var.c);
        String str = x90Var.d;
        if (str != null) {
            bArr = str.getBytes(h13.a);
        } else {
            bArr = null;
        }
        ft7Var.a(e, bArr);
    }
}
