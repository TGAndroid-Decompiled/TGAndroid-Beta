package defpackage;
public final class eo6 implements g87 {
    public g87[] a;

    @Override
    public final f89 a(Class cls) {
        g87[] g87VarArr;
        for (g87 g87Var : this.a) {
            if (g87Var.b(cls)) {
                return g87Var.a(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (g87 g87Var : this.a) {
            if (g87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
