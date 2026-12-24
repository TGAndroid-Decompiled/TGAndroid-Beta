package defpackage;
public abstract class hke {
    public static a41 a(int i, y31 y31Var, int i2) {
        int i3 = i2 & 2;
        y31 y31Var2 = y31.a;
        if (i3 != 0) {
            y31Var = y31Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (y31Var == y31Var2) {
                            return new a41(i);
                        }
                        return new ox2(i, y31Var);
                    }
                    return new a41(Integer.MAX_VALUE);
                } else if (y31Var == y31Var2) {
                    return new a41(0);
                } else {
                    return new ox2(1, y31Var);
                }
            } else if (y31Var == y31Var2) {
                return new ox2(1, y31.b);
            } else {
                wo6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (y31Var == y31Var2) {
            ci1.p.getClass();
            return new a41(bi1.b);
        } else {
            return new ox2(1, y31Var);
        }
    }
}
