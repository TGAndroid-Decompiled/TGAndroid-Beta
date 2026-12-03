package defpackage;
public final class d37 implements l37 {
    public final byte a;
    public final l37 b;

    public d37(l37 l37Var, byte b) {
        this.a = b;
        this.b = l37Var;
    }

    @Override
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        byte b = this.a;
        l37 l37Var = this.b;
        switch (b) {
            case 0:
                if (u17Var == null) {
                    o37.e(null, t07Var, i, l37Var, new dh(t07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return o37.e(u17Var, t07Var, i, l37Var, new jf(u17Var, t07Var, i, (byte) 9));
        }
    }
}
