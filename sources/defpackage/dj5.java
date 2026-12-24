package defpackage;
public final class dj5 extends zq {
    public final yl5 c;

    public dj5(yl5 yl5Var) {
        this.c = yl5Var;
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
