package defpackage;
public final class n47 implements v47 {
    public final byte a;
    public final v47 b;

    public n47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                if (e37Var == null) {
                    y47.e(null, d27Var, i, v47Var, new ph(d27Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return y47.e(e37Var, d27Var, i, v47Var, new vf(e37Var, d27Var, i, (byte) 9));
        }
    }
}
