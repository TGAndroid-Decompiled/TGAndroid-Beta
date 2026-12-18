package defpackage;
public abstract class rhe {
    public static a31 a(int i, y21 y21Var, int i2) {
        int i3 = i2 & 2;
        y21 y21Var2 = y21.a;
        if (i3 != 0) {
            y21Var = y21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (y21Var == y21Var2) {
                            return new a31(i);
                        }
                        return new lw2(i, y21Var);
                    }
                    return new a31(Integer.MAX_VALUE);
                } else if (y21Var == y21Var2) {
                    return new a31(0);
                } else {
                    return new lw2(1, y21Var);
                }
            } else if (y21Var == y21Var2) {
                return new lw2(1, y21.b);
            } else {
                nn6.k("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (y21Var == y21Var2) {
            eh1.p.getClass();
            return new a31(dh1.b);
        } else {
            return new lw2(1, y21Var);
        }
    }
}
