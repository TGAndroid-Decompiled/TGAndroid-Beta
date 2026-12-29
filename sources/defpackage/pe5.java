package defpackage;
public final class pe5 extends kq {
    public final byte c;
    public final og5 d;

    public pe5(og5 og5Var, byte b) {
        this.c = b;
        this.d = og5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        jg5 jg5Var;
        int i3;
        int i4;
        int i5;
        byte b = this.c;
        og5 og5Var = this.d;
        switch (b) {
            case 0:
                if (og5.t5) {
                    i2 = 6;
                } else {
                    i2 = 2;
                }
                if (!og5.u5 && i >= (i3 = (jg5Var = og5Var.H1).K) && i < (i4 = jg5Var.L)) {
                    int i6 = i4 - i3;
                    if (i == i4 - 1 && (og5.t5 || i6 % 2 != 0)) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                    if (og5.t5) {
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
                int size = og5Var.f4.e.size();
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
