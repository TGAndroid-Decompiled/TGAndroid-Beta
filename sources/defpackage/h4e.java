package defpackage;
public abstract class h4e {
    public static d21 a(int i, b21 b21Var, int i2) {
        int i3 = i2 & 2;
        b21 b21Var2 = b21.a;
        if (i3 != 0) {
            b21Var = b21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (b21Var == b21Var2) {
                            return new d21(i);
                        }
                        return new pu2(i, b21Var);
                    }
                    return new d21(Integer.MAX_VALUE);
                } else if (b21Var == b21Var2) {
                    return new d21(0);
                } else {
                    return new pu2(1, b21Var);
                }
            } else if (b21Var == b21Var2) {
                return new pu2(1, b21.b);
            } else {
                eg6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (b21Var == b21Var2) {
            eg1.p.getClass();
            return new d21(dg1.b);
        } else {
            return new pu2(1, b21Var);
        }
    }
}
