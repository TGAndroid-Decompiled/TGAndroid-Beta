package defpackage;

import java.util.Map;
public final class go5 extends y1a {
    public final Map K;
    public hu3 L;

    public go5(y37 y37Var, pu3 pu3Var, mu3 mu3Var, Map map) {
        super(y37Var, pu3Var, mu3Var);
        this.K = map;
    }

    @Override
    public final is4 q(is4 is4Var) {
        hu3 hu3Var;
        hu3 hu3Var2 = this.L;
        if (hu3Var2 == null) {
            hu3Var2 = is4Var.x;
        }
        if (hu3Var2 != null && (hu3Var = (hu3) this.K.get(hu3Var2.c)) != null) {
            hu3Var2 = hu3Var;
        }
        nm7 nm7Var = is4Var.m;
        nm7 nm7Var2 = null;
        if (nm7Var != null) {
            lm7[] lm7VarArr = nm7Var.a;
            int length = lm7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    lm7 lm7Var = lm7VarArr[i];
                    if ((lm7Var instanceof yv8) && "com.apple.streaming.transportStreamTimestamp".equals(((yv8) lm7Var).b)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                if (length != 1) {
                    lm7[] lm7VarArr2 = new lm7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            lm7VarArr2[i2 < i ? i2 : i2 - 1] = lm7VarArr[i2];
                        }
                    }
                    nm7Var2 = new nm7(lm7VarArr2);
                }
            }
            if (hu3Var2 == is4Var.x || nm7Var != is4Var.m) {
                hs4 a = is4Var.a();
                a.w = hu3Var2;
                a.l = nm7Var;
                is4Var = new is4(a);
            }
            return super.q(is4Var);
        }
        nm7Var = nm7Var2;
        if (hu3Var2 == is4Var.x) {
        }
        hs4 a2 = is4Var.a();
        a2.w = hu3Var2;
        a2.l = nm7Var;
        is4Var = new is4(a2);
        return super.q(is4Var);
    }
}
