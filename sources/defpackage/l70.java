package defpackage;
public final class l70 implements sy7 {
    public static final l70 a = new Object();
    public static final ce4 b = ce4.c("baseAddress");
    public static final ce4 c = ce4.c("size");
    public static final ce4 d = ce4.c("name");
    public static final ce4 e = ce4.c("uuid");

    @Override
    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        r13 r13Var = (r13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, ((fa0) r13Var).a);
        fa0 fa0Var = (fa0) r13Var;
        ty7Var.g(c, fa0Var.b);
        ty7Var.a(d, fa0Var.c);
        String str = fa0Var.d;
        if (str != null) {
            bArr = str.getBytes(i23.a);
        } else {
            bArr = null;
        }
        ty7Var.a(e, bArr);
    }
}
