package defpackage;
public final class ia5 extends kp {
    public final dd5 c;

    public ia5(dd5 dd5Var) {
        this.c = dd5Var;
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
