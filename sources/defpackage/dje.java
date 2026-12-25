package defpackage;
public abstract class dje {
    public static y31 a(int i, w31 w31Var, int i2) {
        int i3 = i2 & 2;
        w31 w31Var2 = w31.a;
        if (i3 != 0) {
            w31Var = w31Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (w31Var == w31Var2) {
                            return new y31(i);
                        }
                        return new mx2(i, w31Var);
                    }
                    return new y31(Integer.MAX_VALUE);
                } else if (w31Var == w31Var2) {
                    return new y31(0);
                } else {
                    return new mx2(1, w31Var);
                }
            } else if (w31Var == w31Var2) {
                return new mx2(1, w31.b);
            } else {
                to6.k("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (w31Var == w31Var2) {
            ai1.p.getClass();
            return new y31(zh1.b);
        } else {
            return new mx2(1, w31Var);
        }
    }
}
