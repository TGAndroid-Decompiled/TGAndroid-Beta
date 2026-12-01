package defpackage;
public final class k27 implements s27 {
    public final byte a;
    public final s27 b;

    public k27(s27 s27Var, byte b) {
        this.a = b;
        this.b = s27Var;
    }

    @Override
    public final Object n(b17 b17Var, a07 a07Var, int i) {
        byte b = this.a;
        s27 s27Var = this.b;
        switch (b) {
            case 0:
                if (b17Var == null) {
                    v27.e(null, a07Var, i, s27Var, new vg(a07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return v27.e(b17Var, a07Var, i, s27Var, new af(b17Var, a07Var, i, (byte) 9));
        }
    }
}
