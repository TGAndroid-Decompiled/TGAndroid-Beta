package defpackage;
public final class va5 extends qp {
    public final td5 c;

    public va5(td5 td5Var) {
        this.c = td5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        od5 od5Var;
        int i3;
        int i4;
        int i5;
        if (td5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!td5.r5 && i >= (i3 = (od5Var = this.c.E1).H) && i < (i4 = od5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (td5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (td5.q5) {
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
