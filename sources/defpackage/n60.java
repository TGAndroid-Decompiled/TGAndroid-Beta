package defpackage;
public final class n60 implements gv7 {
    public static final n60 a = new Object();
    public static final qc4 b = qc4.c("baseAddress");
    public static final qc4 c = qc4.c("size");
    public static final qc4 d = qc4.c("name");
    public static final qc4 e = qc4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        o03 o03Var = (o03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((h90) o03Var).a);
        h90 h90Var = (h90) o03Var;
        hv7Var.g(c, h90Var.b);
        hv7Var.a(d, h90Var.c);
        String str = h90Var.d;
        if (str != null) {
            bArr = str.getBytes(f13.a);
        } else {
            bArr = null;
        }
        hv7Var.a(e, bArr);
    }
}
