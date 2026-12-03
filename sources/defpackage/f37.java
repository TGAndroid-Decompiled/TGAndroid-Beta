package defpackage;
public final class f37 implements n37 {
    public final byte a;
    public final n37 b;

    public f37(n37 n37Var, byte b) {
        this.a = b;
        this.b = n37Var;
    }

    @Override
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        byte b = this.a;
        n37 n37Var = this.b;
        switch (b) {
            case 0:
                if (w17Var == null) {
                    q37.e(null, u07Var, i, n37Var, new eh(u07Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return q37.e(w17Var, u07Var, i, n37Var, new kf(w17Var, u07Var, i, (byte) 9));
        }
    }
}
