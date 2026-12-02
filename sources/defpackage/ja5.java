package defpackage;
public final class ja5 extends kp {
    public final ed5 c;

    public ja5(ed5 ed5Var) {
        this.c = ed5Var;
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
