package defpackage;
public final class m70 implements gz7 {
    public static final m70 a = new Object();
    public static final se4 b = se4.c("baseAddress");
    public static final se4 c = se4.c("size");
    public static final se4 d = se4.c("name");
    public static final se4 e = se4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        b23 b23Var = (b23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, ((ga0) b23Var).a);
        ga0 ga0Var = (ga0) b23Var;
        hz7Var.g(c, ga0Var.b);
        hz7Var.a(d, ga0Var.c);
        String str = ga0Var.d;
        if (str != null) {
            bArr = str.getBytes(s23.a);
        } else {
            bArr = null;
        }
        hz7Var.a(e, bArr);
    }
}
