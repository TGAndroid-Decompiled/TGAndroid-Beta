package defpackage;
public final class ha5 extends lp {
    public final fd5 c;

    public ha5(fd5 fd5Var) {
        this.c = fd5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        ad5 ad5Var;
        int i3;
        int i4;
        int i5;
        if (fd5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!fd5.r5 && i >= (i3 = (ad5Var = this.c.E1).H) && i < (i4 = ad5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (fd5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (fd5.q5) {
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
