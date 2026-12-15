package defpackage;
public final class i57 implements q57 {
    public final byte a;
    public final q57 b;

    public i57(q57 q57Var, byte b) {
        this.a = b;
        this.b = q57Var;
    }

    @Override
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        byte b = this.a;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                if (a47Var == null) {
                    t57.e(null, x27Var, i, q57Var, new qh(x27Var, i, (byte) 13));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return t57.e(a47Var, x27Var, i, q57Var, new wf(a47Var, x27Var, i, (byte) 9));
        }
    }
}
