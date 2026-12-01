package defpackage;
public final class o95 extends xo {
    public final jc5 c;

    public o95(jc5 jc5Var) {
        this.c = jc5Var;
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
