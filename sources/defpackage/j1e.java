package defpackage;
public abstract class j1e {
    public static l11 a(int i, j11 j11Var, int i2) {
        int i3 = i2 & 2;
        j11 j11Var2 = j11.a;
        if (i3 != 0) {
            j11Var = j11Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (j11Var == j11Var2) {
                            return new l11(i);
                        }
                        return new st2(i, j11Var);
                    }
                    return new l11(Integer.MAX_VALUE);
                } else if (j11Var == j11Var2) {
                    return new l11(0);
                } else {
                    return new st2(1, j11Var);
                }
            } else if (j11Var == j11Var2) {
                return new st2(1, j11.b);
            } else {
                te6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (j11Var == j11Var2) {
            lf1.p.getClass();
            return new l11(kf1.b);
        } else {
            return new st2(1, j11Var);
        }
    }
}
