package defpackage;
public final class gw6 implements fg7 {
    public fg7[] a;

    @Override
    public final wi9 a(Class cls) {
        fg7[] fg7VarArr;
        for (fg7 fg7Var : this.a) {
            if (fg7Var.b(cls)) {
                return fg7Var.a(cls);
            }
        }
        nhc.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (fg7 fg7Var : this.a) {
            if (fg7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
