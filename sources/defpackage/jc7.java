package defpackage;
public final class jc7 implements rc7 {
    public final byte a;
    public final rc7 b;

    public jc7(rc7 rc7Var, byte b) {
        this.a = b;
        this.b = rc7Var;
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        byte b = this.a;
        rc7 rc7Var = this.b;
        switch (b) {
            case 0:
                if (ab7Var == null) {
                    uc7.e(null, z97Var, i, rc7Var, new qi(z97Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return uc7.e(ab7Var, z97Var, i, rc7Var, new wg(ab7Var, z97Var, i, (byte) 9));
        }
    }
}
