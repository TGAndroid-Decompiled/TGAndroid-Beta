package defpackage;
public final class d60 implements us7 {
    public static final d60 a = new Object();
    public static final ob4 b = ob4.c("baseAddress");
    public static final ob4 c = ob4.c("size");
    public static final ob4 d = ob4.c("name");
    public static final ob4 e = ob4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        uz2 uz2Var = (uz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.g(b, ((x80) uz2Var).a);
        x80 x80Var = (x80) uz2Var;
        vs7Var.g(c, x80Var.b);
        vs7Var.a(d, x80Var.c);
        String str = x80Var.d;
        if (str != null) {
            bArr = str.getBytes(l03.a);
        } else {
            bArr = null;
        }
        vs7Var.a(e, bArr);
    }
}
