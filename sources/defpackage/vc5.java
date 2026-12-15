package defpackage;
public final class vc5 extends yp {
    public final sf5 c;

    public vc5(sf5 sf5Var) {
        this.c = sf5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        nf5 nf5Var;
        int i3;
        int i4;
        int i5;
        if (sf5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!sf5.r5 && i >= (i3 = (nf5Var = this.c.E1).H) && i < (i4 = nf5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (sf5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (sf5.q5) {
                if (i6 == 1) {
                    return 6;
                }
                if (i6 != 2) {
                    return 2;
                }
                return 3;
            }
            return i5;
        }
        return i2;
    }
}
