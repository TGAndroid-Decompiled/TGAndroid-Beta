package defpackage;
public final class ad5 extends yp {
    public final uf5 c;

    public ad5(uf5 uf5Var) {
        this.c = uf5Var;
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
