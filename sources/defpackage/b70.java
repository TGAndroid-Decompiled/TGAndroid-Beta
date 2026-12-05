package defpackage;
public final class b70 implements gx7 {
    public static final b70 a = new Object();
    public static final ud4 b = ud4.c("baseAddress");
    public static final ud4 c = ud4.c("size");
    public static final ud4 d = ud4.c("name");
    public static final ud4 e = ud4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        h13 h13Var = (h13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((v90) h13Var).a);
        v90 v90Var = (v90) h13Var;
        hx7Var.g(c, v90Var.b);
        hx7Var.a(d, v90Var.c);
        String str = v90Var.d;
        if (str != null) {
            bArr = str.getBytes(y13.a);
        } else {
            bArr = null;
        }
        hx7Var.a(e, bArr);
    }
}
