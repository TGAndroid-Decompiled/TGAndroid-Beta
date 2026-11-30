package defpackage;
public final class k75 extends yo {
    public final ha5 c;

    public k75(ha5 ha5Var) {
        this.c = ha5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        ca5 ca5Var;
        int i3;
        int i4;
        int i5;
        if (ha5.u5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!ha5.v5 && i >= (i3 = (ca5Var = this.c.I1).H) && i < (i4 = ca5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (ha5.u5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (ha5.u5) {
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
