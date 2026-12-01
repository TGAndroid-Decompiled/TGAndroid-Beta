package defpackage;
public final class m95 extends xo {
    public final jc5 c;

    public m95(jc5 jc5Var) {
        this.c = jc5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        ec5 ec5Var;
        int i3;
        int i4;
        int i5;
        if (jc5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!jc5.r5 && i >= (i3 = (ec5Var = this.c.E1).H) && i < (i4 = ec5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (jc5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (jc5.q5) {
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
