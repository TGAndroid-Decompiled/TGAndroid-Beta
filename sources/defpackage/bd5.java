package defpackage;
public final class bd5 extends yp {
    public final vf5 c;

    public bd5(vf5 vf5Var) {
        this.c = vf5Var;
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
