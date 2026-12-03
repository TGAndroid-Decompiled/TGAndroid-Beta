package defpackage;
public final class fa5 extends kp {
    public final dd5 c;

    public fa5(dd5 dd5Var) {
        this.c = dd5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        yc5 yc5Var;
        int i3;
        int i4;
        int i5;
        if (dd5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!dd5.r5 && i >= (i3 = (yc5Var = this.c.E1).H) && i < (i4 = yc5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (dd5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (dd5.q5) {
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
