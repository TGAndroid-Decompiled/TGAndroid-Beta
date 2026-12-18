package defpackage;
public final class th5 extends zp {
    public final rk5 c;

    public th5(rk5 rk5Var) {
        this.c = rk5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        mk5 mk5Var;
        int i3;
        int i4;
        int i5;
        if (rk5.t5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!rk5.u5 && i >= (i3 = (mk5Var = this.c.H1).K) && i < (i4 = mk5Var.L)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (rk5.t5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (rk5.t5) {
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
