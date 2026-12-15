package defpackage;
public final class o57 implements w57 {
    public final byte a;
    public final w57 b;

    public o57(w57 w57Var, byte b) {
        this.a = b;
        this.b = w57Var;
    }

    @Override
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        byte b = this.a;
        w57 w57Var = this.b;
        switch (b) {
            case 0:
                if (g47Var == null) {
                    z57.e(null, d37Var, i, w57Var, new qh(d37Var, i, (byte) 13));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return z57.e(g47Var, d37Var, i, w57Var, new wf(g47Var, d37Var, i, (byte) 9));
        }
    }
}
