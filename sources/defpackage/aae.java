package defpackage;
public abstract class aae {
    public static f21 a(int i, d21 d21Var, int i2) {
        int i3 = i2 & 2;
        d21 d21Var2 = d21.a;
        if (i3 != 0) {
            d21Var = d21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (d21Var == d21Var2) {
                            return new f21(i);
                        }
                        return new dv2(i, d21Var);
                    }
                    return new f21(Integer.MAX_VALUE);
                } else if (d21Var == d21Var2) {
                    return new f21(0);
                } else {
                    return new dv2(1, d21Var);
                }
            } else if (d21Var == d21Var2) {
                return new dv2(1, d21.b);
            } else {
                vi6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (d21Var == d21Var2) {
            hg1.p.getClass();
            return new f21(gg1.b);
        } else {
            return new dv2(1, d21Var);
        }
    }
}
