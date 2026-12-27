package defpackage;
public final class ui5 extends xq {
    public final pl5 c;

    public ui5(pl5 pl5Var) {
        this.c = pl5Var;
    }

    @Override
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size > 1 && size != 2) {
            if (size != 3 || i == 0 || i == 1) {
                return 3;
            }
            return 6;
        }
        return 6;
    }
}
