package defpackage;
public final class l27 implements t27 {
    public final byte a;
    public final t27 b;

    public l27(t27 t27Var, byte b) {
        this.a = b;
        this.b = t27Var;
    }

    @Override
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        byte b = this.a;
        t27 t27Var = this.b;
        switch (b) {
            case 0:
                if (c17Var == null) {
                    w27.e(null, b07Var, i, t27Var, new vg(b07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return w27.e(c17Var, b07Var, i, t27Var, new af(c17Var, b07Var, i, (byte) 9));
        }
    }
}
