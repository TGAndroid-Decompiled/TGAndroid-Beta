package defpackage;
public final class p37 implements x37 {
    public final byte a;
    public final x37 b;

    public p37(x37 x37Var, byte b) {
        this.a = b;
        this.b = x37Var;
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        byte b = this.a;
        x37 x37Var = this.b;
        switch (b) {
            case 0:
                if (g27Var == null) {
                    a47.e(null, f17Var, i, x37Var, new eh(f17Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return a47.e(g27Var, f17Var, i, x37Var, new kf(g27Var, f17Var, i, (byte) 9));
        }
    }
}
