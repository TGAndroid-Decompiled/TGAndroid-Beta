package defpackage;
public final class do6 implements f87 {
    public f87[] a;

    @Override
    public final f89 a(Class cls) {
        f87[] f87VarArr;
        for (f87 f87Var : this.a) {
            if (f87Var.b(cls)) {
                return f87Var.a(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (f87 f87Var : this.a) {
            if (f87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
