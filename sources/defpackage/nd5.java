package defpackage;
public final class nd5 extends yp {
    public final jg5 c;

    public nd5(jg5 jg5Var) {
        this.c = jg5Var;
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
