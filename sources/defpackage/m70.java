package defpackage;
public final class m70 implements fz7 {
    public static final m70 a = new Object();
    public static final re4 b = re4.c("baseAddress");
    public static final re4 c = re4.c("size");
    public static final re4 d = re4.c("name");
    public static final re4 e = re4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        b23 b23Var = (b23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        gz7Var.g(c, ga0Var.b);
        gz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        if (str != null) {
            bArr = str.getBytes(s23.a);
        } else {
            bArr = null;
        }
        gz7Var.a(e, bArr);
    }
}
