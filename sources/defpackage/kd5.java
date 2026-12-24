package defpackage;
public final class kd5 extends yp {
    public final jg5 c;

    public kd5(jg5 jg5Var) {
        this.c = jg5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        eg5 eg5Var;
        int i3;
        int i4;
        int i5;
        if (jg5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!jg5.r5 && i >= (i3 = (eg5Var = this.c.E1).H) && i < (i4 = eg5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (jg5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (jg5.q5) {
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
