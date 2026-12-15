package defpackage;
public final class m57 implements u57 {
    public final byte a;
    public final u57 b;

    public m57(u57 u57Var, byte b) {
        this.a = b;
        this.b = u57Var;
    }

    @Override
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        byte b = this.a;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                if (e47Var == null) {
                    x57.e(null, b37Var, i, u57Var, new qh(b37Var, i, (byte) 13));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return x57.e(e47Var, b37Var, i, u57Var, new wf(e47Var, b37Var, i, (byte) 9));
        }
    }
}
