package defpackage;
public final class l70 implements fy7 {
    public static final l70 a = new Object();
    public static final be4 b = be4.c("baseAddress");
    public static final be4 c = be4.c("size");
    public static final be4 d = be4.c("name");
    public static final be4 e = be4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        p13 p13Var = (p13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ((fa0) p13Var).a);
        fa0 fa0Var = (fa0) p13Var;
        gy7Var.g(c, fa0Var.b);
        gy7Var.a(d, fa0Var.c);
        String str = fa0Var.d;
        if (str != null) {
            bArr = str.getBytes(g23.a);
        } else {
            bArr = null;
        }
        gy7Var.a(e, bArr);
    }
}
