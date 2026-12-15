package defpackage;
public final class ad5 extends yp {
    public final xf5 c;

    public ad5(xf5 xf5Var) {
        this.c = xf5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        sf5 sf5Var;
        int i3;
        int i4;
        int i5;
        if (xf5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!xf5.r5 && i >= (i3 = (sf5Var = this.c.E1).H) && i < (i4 = sf5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (xf5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (xf5.q5) {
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
