package defpackage;
public final class k07 implements t07 {
    public final byte a;
    public final t07 b;

    public k07(t07 t07Var, byte b) {
        this.a = b;
        this.b = t07Var;
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        byte b = this.a;
        t07 t07Var = this.b;
        switch (b) {
            case 0:
                if (cz6Var == null) {
                    w07.e(null, by6Var, i, t07Var, new vg(by6Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return w07.e(cz6Var, by6Var, i, t07Var, new af(cz6Var, by6Var, i, (byte) 9));
        }
    }
}
