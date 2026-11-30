package defpackage;
public final class d60 implements cu7 {
    public static final d60 a = new Object();
    public static final ub4 b = ub4.c("baseAddress");
    public static final ub4 c = ub4.c("size");
    public static final ub4 d = ub4.c("name");
    public static final ub4 e = ub4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        vz2 vz2Var = (vz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.g(b, ((x80) vz2Var).a);
        x80 x80Var = (x80) vz2Var;
        du7Var.g(c, x80Var.b);
        du7Var.a(d, x80Var.c);
        String str = x80Var.d;
        if (str != null) {
            bArr = str.getBytes(m03.a);
        } else {
            bArr = null;
        }
        du7Var.a(e, bArr);
    }
}
