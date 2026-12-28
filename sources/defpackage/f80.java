package defpackage;
public final class f80 implements mz7 {
    public static final f80 a = new Object();
    public static final kf4 b = kf4.c("baseAddress");
    public static final kf4 c = kf4.c("size");
    public static final kf4 d = kf4.c("name");
    public static final kf4 e = kf4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        g13 g13Var = (g13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((za0) g13Var).a);
        za0 za0Var = (za0) g13Var;
        nz7Var.g(c, za0Var.b);
        nz7Var.a(d, za0Var.c);
        String str = za0Var.d;
        if (str != null) {
            bArr = str.getBytes(x13.a);
        } else {
            bArr = null;
        }
        nz7Var.a(e, bArr);
    }
}
