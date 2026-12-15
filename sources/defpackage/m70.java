package defpackage;
public final class m70 implements cz7 {
    public static final m70 a = new Object();
    public static final pe4 b = pe4.c("baseAddress");
    public static final pe4 c = pe4.c("size");
    public static final pe4 d = pe4.c("name");
    public static final pe4 e = pe4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        b23 b23Var = (b23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        dz7Var.g(c, ga0Var.b);
        dz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        if (str != null) {
            bArr = str.getBytes(s23.a);
        } else {
            bArr = null;
        }
        dz7Var.a(e, bArr);
    }
}
