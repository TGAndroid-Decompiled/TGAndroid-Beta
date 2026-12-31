package defpackage;
public final class a80 implements lw7 {
    public static final a80 a = new Object();
    public static final hd4 b = hd4.c("baseAddress");
    public static final hd4 c = hd4.c("size");
    public static final hd4 d = hd4.c("name");
    public static final hd4 e = hd4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        sz2 sz2Var = (sz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((ua0) sz2Var).a);
        ua0 ua0Var = (ua0) sz2Var;
        mw7Var.g(c, ua0Var.b);
        mw7Var.a(d, ua0Var.c);
        String str = ua0Var.d;
        if (str != null) {
            bArr = str.getBytes(j03.a);
        } else {
            bArr = null;
        }
        mw7Var.a(e, bArr);
    }
}
