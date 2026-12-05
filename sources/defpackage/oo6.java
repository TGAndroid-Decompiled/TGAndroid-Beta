package defpackage;
public final class oo6 implements q87 {
    public q87[] a;

    @Override
    public final o99 a(Class cls) {
        q87[] q87VarArr;
        for (q87 q87Var : this.a) {
            if (q87Var.b(cls)) {
                return q87Var.a(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (q87 q87Var : this.a) {
            if (q87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
