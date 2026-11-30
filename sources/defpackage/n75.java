package defpackage;
public final class n75 extends yo {
    public final ha5 c;

    public n75(ha5 ha5Var) {
        this.c = ha5Var;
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
