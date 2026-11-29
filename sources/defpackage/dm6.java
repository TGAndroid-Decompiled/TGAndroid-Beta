package defpackage;
public final class dm6 implements e67 {
    public e67[] a;

    @Override
    public final k59 a(Class cls) {
        e67[] e67VarArr;
        for (e67 e67Var : this.a) {
            if (e67Var.b(cls)) {
                return e67Var.a(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (e67 e67Var : this.a) {
            if (e67Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
