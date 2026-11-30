package defpackage;
public final class m17 implements u17 {
    public final byte a;
    public final u17 b;

    public m17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    @Override
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                if (d07Var == null) {
                    x17.e(null, cz6Var, i, u17Var, new wg(cz6Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return x17.e(d07Var, cz6Var, i, u17Var, new bf(d07Var, cz6Var, i, (byte) 9));
        }
    }
}
