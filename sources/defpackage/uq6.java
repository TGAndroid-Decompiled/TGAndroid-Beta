package defpackage;
public final class uq6 implements ja7 {
    public ja7[] a;

    @Override
    public final ub9 a(Class cls) {
        ja7[] ja7VarArr;
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return ja7Var.a(cls);
            }
        }
        gfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
