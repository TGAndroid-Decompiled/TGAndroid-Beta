package defpackage;
public final class bq6 implements ba7 {
    public ba7[] a;

    @Override
    public final cb9 a(Class cls) {
        ba7[] ba7VarArr;
        for (ba7 ba7Var : this.a) {
            if (ba7Var.b(cls)) {
                return ba7Var.a(cls);
            }
        }
        ffc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (ba7 ba7Var : this.a) {
            if (ba7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
