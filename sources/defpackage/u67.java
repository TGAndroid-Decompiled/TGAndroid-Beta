package defpackage;
public final class u67 implements c77 {
    public final byte a;
    public final c77 b;

    public u67(c77 c77Var, byte b) {
        this.a = b;
        this.b = c77Var;
    }

    @Override
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        byte b = this.a;
        c77 c77Var = this.b;
        switch (b) {
            case 0:
                if (l57Var == null) {
                    f77.e(null, j47Var, i, c77Var, new oi(j47Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return f77.e(l57Var, j47Var, i, c77Var, new tg(l57Var, j47Var, i, (byte) 9));
        }
    }
}
