package defpackage;
public abstract class s3g {
    public static u31 a(int i, s31 s31Var, int i2) {
        int i3 = i2 & 2;
        s31 s31Var2 = s31.a;
        if (i3 != 0) {
            s31Var = s31Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (s31Var == s31Var2) {
                            return new u31(i);
                        }
                        return new gx2(i, s31Var);
                    }
                    return new u31(Integer.MAX_VALUE);
                } else if (s31Var == s31Var2) {
                    return new u31(0);
                } else {
                    return new gx2(1, s31Var);
                }
            } else if (s31Var == s31Var2) {
                return new gx2(1, s31.b);
            } else {
                po6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (s31Var == s31Var2) {
            wh1.p.getClass();
            return new u31(vh1.b);
        } else {
            return new gx2(1, s31Var);
        }
    }
}
