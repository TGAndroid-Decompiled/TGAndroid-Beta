package defpackage;
public final class e37 implements m37 {
    public final byte a;
    public final m37 b;

    public e37(m37 m37Var, byte b) {
        this.a = b;
        this.b = m37Var;
    }

    @Override
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        byte b = this.a;
        m37 m37Var = this.b;
        switch (b) {
            case 0:
                if (v17Var == null) {
                    p37.e(null, u07Var, i, m37Var, new dh(u07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return p37.e(v17Var, u07Var, i, m37Var, new jf(v17Var, u07Var, i, (byte) 9));
        }
    }
}
