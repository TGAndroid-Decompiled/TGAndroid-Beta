package defpackage;
public final class n60 implements hv7 {
    public static final n60 a = new Object();
    public static final pc4 b = pc4.c("baseAddress");
    public static final pc4 c = pc4.c("size");
    public static final pc4 d = pc4.c("name");
    public static final pc4 e = pc4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        o03 o03Var = (o03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, ((h90) o03Var).a);
        h90 h90Var = (h90) o03Var;
        iv7Var.g(c, h90Var.b);
        iv7Var.a(d, h90Var.c);
        String str = h90Var.d;
        if (str != null) {
            bArr = str.getBytes(f13.a);
        } else {
            bArr = null;
        }
        iv7Var.a(e, bArr);
    }
}
