package defpackage;
public abstract class a5e {
    public static i21 a(int i, g21 g21Var, int i2) {
        int i3 = i2 & 2;
        g21 g21Var2 = g21.a;
        if (i3 != 0) {
            g21Var = g21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (g21Var == g21Var2) {
                            return new i21(i);
                        }
                        return new uu2(i, g21Var);
                    }
                    return new i21(Integer.MAX_VALUE);
                } else if (g21Var == g21Var2) {
                    return new i21(0);
                } else {
                    return new uu2(1, g21Var);
                }
            } else if (g21Var == g21Var2) {
                return new uu2(1, g21.b);
            } else {
                jh6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (g21Var == g21Var2) {
            ig1.p.getClass();
            return new i21(hg1.b);
        } else {
            return new uu2(1, g21Var);
        }
    }
}
