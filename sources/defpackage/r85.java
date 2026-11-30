package defpackage;
public final class r85 extends yo {
    public final lb5 c;

    public r85(lb5 lb5Var) {
        this.c = lb5Var;
    }

    @Override
    public final int i(int i) {
        int size = this.c.g4.e.size();
        if (size > 1 && size != 2) {
            if (size != 3 || i == 0 || i == 1) {
                return 3;
            }
            return 6;
        }
        return 6;
    }
}
