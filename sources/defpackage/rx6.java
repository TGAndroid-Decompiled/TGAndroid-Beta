package defpackage;
public final class rx6 implements rh7 {
    public rh7[] a;

    @Override
    public final rk9 a(Class cls) {
        rh7[] rh7VarArr;
        for (rh7 rh7Var : this.a) {
            if (rh7Var.b(cls)) {
                return rh7Var.a(cls);
            }
        }
        yid.d("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (rh7 rh7Var : this.a) {
            if (rh7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
