package defpackage;
public final class ox6 implements ch7 {
    public ch7[] a;

    @Override
    public final qj9 a(Class cls) {
        ch7[] ch7VarArr;
        for (ch7 ch7Var : this.a) {
            if (ch7Var.b(cls)) {
                return ch7Var.a(cls);
            }
        }
        bid.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (ch7 ch7Var : this.a) {
            if (ch7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
