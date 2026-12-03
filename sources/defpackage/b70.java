package defpackage;
public final class b70 implements xv7 {
    public static final b70 a = new Object();
    public static final ld4 b = ld4.c("baseAddress");
    public static final ld4 c = ld4.c("size");
    public static final ld4 d = ld4.c("name");
    public static final ld4 e = ld4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        i13 i13Var = (i13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        yv7Var.g(c, v90Var.b);
        yv7Var.a(d, v90Var.c);
        String str = v90Var.d;
        if (str != null) {
            bArr = str.getBytes(z13.a);
        } else {
            bArr = null;
        }
        yv7Var.a(e, bArr);
    }
}
