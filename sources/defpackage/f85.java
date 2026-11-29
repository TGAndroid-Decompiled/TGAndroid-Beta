package defpackage;
public final class f85 extends yp {
    public final db5 c;

    public f85(db5 db5Var) {
        this.c = db5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        ya5 ya5Var;
        int i3;
        int i4;
        int i5;
        if (db5.u5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!db5.v5 && i >= (i3 = (ya5Var = this.c.I1).H) && i < (i4 = ya5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (db5.u5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (db5.u5) {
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
