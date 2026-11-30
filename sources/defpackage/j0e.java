package defpackage;
public abstract class j0e {
    public static a11 a(int i, y01 y01Var, int i2) {
        int i3 = i2 & 2;
        y01 y01Var2 = y01.a;
        if (i3 != 0) {
            y01Var = y01Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (y01Var == y01Var2) {
                            return new a11(i);
                        }
                        return new zs2(i, y01Var);
                    }
                    return new a11(Integer.MAX_VALUE);
                } else if (y01Var == y01Var2) {
                    return new a11(0);
                } else {
                    return new zs2(1, y01Var);
                }
            } else if (y01Var == y01Var2) {
                return new zs2(1, y01.b);
            } else {
                wd6.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (y01Var == y01Var2) {
            ze1.p.getClass();
            return new a11(ye1.b);
        } else {
            return new zs2(1, y01Var);
        }
    }
}
