package defpackage;
public final class a70 implements wv7 {
    public static final a70 a = new Object();
    public static final kd4 b = kd4.c("baseAddress");
    public static final kd4 c = kd4.c("size");
    public static final kd4 d = kd4.c("name");
    public static final kd4 e = kd4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        h13 h13Var = (h13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((u90) h13Var).a);
        u90 u90Var = (u90) h13Var;
        xv7Var.g(c, u90Var.b);
        xv7Var.a(d, u90Var.c);
        String str = u90Var.d;
        if (str != null) {
            bArr = str.getBytes(y13.a);
        } else {
            bArr = null;
        }
        xv7Var.a(e, bArr);
    }
}
