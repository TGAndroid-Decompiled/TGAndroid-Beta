package defpackage;
public final class vb5 extends mq {
    public final byte c;
    public final rd5 d;

    public vb5(rd5 rd5Var, byte b) {
        this.c = b;
        this.d = rd5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        md5 md5Var;
        int i3;
        int i4;
        int i5;
        byte b = this.c;
        rd5 rd5Var = this.d;
        switch (b) {
            case 0:
                if (rd5.t5) {
                    i2 = 6;
                } else {
                    i2 = 2;
                }
                if (!rd5.u5 && i >= (i3 = (md5Var = rd5Var.H1).K) && i < (i4 = md5Var.L)) {
                    int i6 = i4 - i3;
                    if (i == i4 - 1 && (rd5.t5 || i6 % 2 != 0)) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                    if (rd5.t5) {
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
                int size = rd5Var.f4.e.size();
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
