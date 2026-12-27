package defpackage;
public final class ri5 extends xq {
    public final pl5 c;

    public ri5(pl5 pl5Var) {
        this.c = pl5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        kl5 kl5Var;
        int i3;
        int i4;
        int i5;
        if (pl5.t5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!pl5.u5 && i >= (i3 = (kl5Var = this.c.H1).K) && i < (i4 = kl5Var.L)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (pl5.t5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (pl5.t5) {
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
