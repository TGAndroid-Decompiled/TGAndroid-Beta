package defpackage;
public final class v37 implements d47 {
    public final byte a;
    public final d47 b;

    public v37(d47 d47Var, byte b) {
        this.a = b;
        this.b = d47Var;
    }

    @Override
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        byte b = this.a;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (m27Var == null) {
                    g47.e(null, l17Var, i, d47Var, new kh(l17Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return g47.e(m27Var, l17Var, i, d47Var, new qf(m27Var, l17Var, i, (byte) 9));
        }
    }
}
