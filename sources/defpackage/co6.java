package defpackage;
public final class co6 implements e87 {
    public e87[] a;

    @Override
    public final e89 a(Class cls) {
        e87[] e87VarArr;
        for (e87 e87Var : this.a) {
            if (e87Var.b(cls)) {
                return e87Var.a(cls);
            }
        }
        qkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (e87 e87Var : this.a) {
            if (e87Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
