package defpackage;
public final class aq6 implements o97 {
    public o97[] a;

    @Override
    public final ta9 a(Class cls) {
        o97[] o97VarArr;
        for (o97 o97Var : this.a) {
            if (o97Var.b(cls)) {
                return o97Var.a(cls);
            }
        }
        odc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (o97 o97Var : this.a) {
            if (o97Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
