package defpackage;
public final class sa5 extends lp {
    public final nd5 c;

    public sa5(nd5 nd5Var) {
        this.c = nd5Var;
    }

    @Override
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size > 1 && size != 2) {
            if (size != 3 || i == 0 || i == 1) {
                return 3;
            }
            return 6;
        }
        return 6;
    }
}
