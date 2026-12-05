package defpackage;
public final class pa5 extends lp {
    public final nd5 c;

    public pa5(nd5 nd5Var) {
        this.c = nd5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        id5 id5Var;
        int i3;
        int i4;
        int i5;
        if (nd5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!nd5.r5 && i >= (i3 = (id5Var = this.c.E1).H) && i < (i4 = id5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (nd5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (nd5.q5) {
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
