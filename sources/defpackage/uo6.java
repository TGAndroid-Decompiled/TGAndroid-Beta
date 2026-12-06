package defpackage;
public final class uo6 implements w87 {
    public w87[] a;

    @Override
    public final x99 a(Class cls) {
        w87[] w87VarArr;
        for (w87 w87Var : this.a) {
            if (w87Var.b(cls)) {
                return w87Var.a(cls);
            }
        }
        lec.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (w87 w87Var : this.a) {
            if (w87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
