package defpackage;
public final class o85 extends yo {
    public final lb5 c;

    public o85(lb5 lb5Var) {
        this.c = lb5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        gb5 gb5Var;
        int i3;
        int i4;
        int i5;
        if (lb5.u5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!lb5.v5 && i >= (i3 = (gb5Var = this.c.I1).H) && i < (i4 = gb5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (lb5.u5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (lb5.u5) {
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
