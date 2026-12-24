package defpackage;
public final class aj5 extends zq {
    public final yl5 c;

    public aj5(yl5 yl5Var) {
        this.c = yl5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        tl5 tl5Var;
        int i3;
        int i4;
        int i5;
        if (yl5.t5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!yl5.u5 && i >= (i3 = (tl5Var = this.c.H1).K) && i < (i4 = tl5Var.L)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (yl5.t5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (yl5.t5) {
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
