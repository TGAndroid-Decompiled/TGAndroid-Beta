package defpackage;
public final class ga5 extends kp {
    public final ed5 c;

    public ga5(ed5 ed5Var) {
        this.c = ed5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        zc5 zc5Var;
        int i3;
        int i4;
        int i5;
        if (ed5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!ed5.r5 && i >= (i3 = (zc5Var = this.c.E1).H) && i < (i4 = zc5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (ed5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (ed5.q5) {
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
