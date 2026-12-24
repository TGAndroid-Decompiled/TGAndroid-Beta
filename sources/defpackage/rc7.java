package defpackage;
public final class rc7 implements zc7 {
    public final byte a;
    public final zc7 b;

    public rc7(zc7 zc7Var, byte b) {
        this.a = b;
        this.b = zc7Var;
    }

    @Override
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        byte b = this.a;
        zc7 zc7Var = this.b;
        switch (b) {
            case 0:
                if (ib7Var == null) {
                    cd7.e(null, ha7Var, i, zc7Var, new ri(ha7Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return cd7.e(ib7Var, ha7Var, i, zc7Var, new xg(ib7Var, ha7Var, i, (byte) 9));
        }
    }
}
