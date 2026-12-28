package defpackage;
public final class ne5 extends kq {
    public final byte c;
    public final mg5 d;

    public ne5(mg5 mg5Var, byte b) {
        this.c = b;
        this.d = mg5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        hg5 hg5Var;
        int i3;
        int i4;
        int i5;
        byte b = this.c;
        mg5 mg5Var = this.d;
        switch (b) {
            case 0:
                if (mg5.t5) {
                    i2 = 6;
                } else {
                    i2 = 2;
                }
                if (!mg5.u5 && i >= (i3 = (hg5Var = mg5Var.H1).K) && i < (i4 = hg5Var.L)) {
                    int i6 = i4 - i3;
                    if (i == i4 - 1 && (mg5.t5 || i6 % 2 != 0)) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                    if (mg5.t5) {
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
            default:
                int size = mg5Var.f4.e.size();
                if (size <= 1 || size == 2) {
                    return 6;
                }
                if (size == 3 && i != 0 && i != 1) {
                    return 6;
                }
                return 3;
        }
    }
}
