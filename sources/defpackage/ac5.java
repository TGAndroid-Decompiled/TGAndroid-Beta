package defpackage;
public final class ac5 extends xp {
    public final xe5 c;

    public ac5(xe5 xe5Var) {
        this.c = xe5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        se5 se5Var;
        int i3;
        int i4;
        int i5;
        if (xe5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!xe5.r5 && i >= (i3 = (se5Var = this.c.E1).H) && i < (i4 = se5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (xe5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (xe5.q5) {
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
