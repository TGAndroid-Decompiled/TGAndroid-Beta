package defpackage;
public final class mm6 implements m67 {
    public m67[] a;

    @Override
    public final j69 a(Class cls) {
        m67[] m67VarArr;
        for (m67 m67Var : this.a) {
            if (m67Var.b(cls)) {
                return m67Var.a(cls);
            }
        }
        fhc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (m67 m67Var : this.a) {
            if (m67Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
