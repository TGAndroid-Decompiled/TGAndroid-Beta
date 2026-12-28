package defpackage;
public final class m57 implements u57 {
    public final byte a;
    public final u57 b;

    public m57(u57 u57Var, byte b) {
        this.a = b;
        this.b = u57Var;
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        byte b = this.a;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                if (d47Var == null) {
                    x57.e(null, c37Var, i, u57Var, new oi(c37Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return x57.e(d47Var, c37Var, i, u57Var, new tg(d47Var, c37Var, i, (byte) 9));
        }
    }
}
