package defpackage;
public final class ka5 extends lp {
    public final fd5 c;

    public ka5(fd5 fd5Var) {
        this.c = fd5Var;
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
