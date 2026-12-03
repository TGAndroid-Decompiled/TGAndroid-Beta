package defpackage;
public abstract class m2e {
    public static x11 a(int i, v11 v11Var, int i2) {
        int i3 = i2 & 2;
        v11 v11Var2 = v11.a;
        if (i3 != 0) {
            v11Var = v11Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (v11Var == v11Var2) {
                            return new x11(i);
                        }
                        return new ku2(i, v11Var);
                    }
                    return new x11(Integer.MAX_VALUE);
                } else if (v11Var == v11Var2) {
                    return new x11(0);
                } else {
                    return new ku2(1, v11Var);
                }
            } else if (v11Var == v11Var2) {
                return new ku2(1, v11.b);
            } else {
                nf6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (v11Var == v11Var2) {
            yf1.p.getClass();
            return new x11(xf1.b);
        } else {
            return new ku2(1, v11Var);
        }
    }
}
