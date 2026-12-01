package defpackage;
public final class kn6 implements m77 {
    public m77[] a;

    @Override
    public final l79 a(Class cls) {
        m77[] m77VarArr;
        for (m77 m77Var : this.a) {
            if (m77Var.b(cls)) {
                return m77Var.a(cls);
            }
        }
        kic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (m77 m77Var : this.a) {
            if (m77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
