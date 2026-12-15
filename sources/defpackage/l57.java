package defpackage;
public final class l57 implements t57 {
    public final byte a;
    public final t57 b;

    public l57(t57 t57Var, byte b) {
        this.a = b;
        this.b = t57Var;
    }

    @Override
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        byte b = this.a;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                if (d47Var == null) {
                    w57.e(null, a37Var, i, t57Var, new qh(a37Var, i, (byte) 13));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return w57.e(d47Var, a37Var, i, t57Var, new wf(d47Var, a37Var, i, (byte) 9));
        }
    }
}
