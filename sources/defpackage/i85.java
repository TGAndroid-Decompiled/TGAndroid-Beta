package defpackage;
public final class i85 extends yp {
    public final db5 c;

    public i85(db5 db5Var) {
        this.c = db5Var;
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
