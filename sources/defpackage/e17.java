package defpackage;
public final class e17 implements m17 {
    public final byte a;
    public final m17 b;

    public e17(m17 m17Var, byte b) {
        this.a = b;
        this.b = m17Var;
    }

    @Override
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        byte b = this.a;
        m17 m17Var = this.b;
        switch (b) {
            case 0:
                if (vz6Var == null) {
                    p17.e(null, uy6Var, i, m17Var, new wh(uy6Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return p17.e(vz6Var, uy6Var, i, m17Var, new cg(vz6Var, uy6Var, i, (byte) 9));
        }
    }
}
