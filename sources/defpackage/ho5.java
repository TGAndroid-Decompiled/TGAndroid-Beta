package defpackage;

import java.util.Map;
public final class ho5 extends d1a {
    public final Map K;
    public wu3 L;

    public ho5(bl2 bl2Var, ev3 ev3Var, bv3 bv3Var, Map map) {
        super(bl2Var, ev3Var, bv3Var);
        this.K = map;
    }

    @Override
    public final dt4 q(dt4 dt4Var) {
        wu3 wu3Var;
        wu3 wu3Var2 = this.L;
        if (wu3Var2 == null) {
            wu3Var2 = dt4Var.x;
        }
        if (wu3Var2 != null && (wu3Var = (wu3) this.K.get(wu3Var2.c)) != null) {
            wu3Var2 = wu3Var;
        }
        jm7 jm7Var = dt4Var.m;
        jm7 jm7Var2 = null;
        if (jm7Var != null) {
            hm7[] hm7VarArr = jm7Var.a;
            int length = hm7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    hm7 hm7Var = hm7VarArr[i];
                    if ((hm7Var instanceof mv8) && "com.apple.streaming.transportStreamTimestamp".equals(((mv8) hm7Var).b)) {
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
                    hm7[] hm7VarArr2 = new hm7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            hm7VarArr2[i2 < i ? i2 : i2 - 1] = hm7VarArr[i2];
                        }
                    }
                    jm7Var2 = new jm7(hm7VarArr2);
                }
            }
            if (wu3Var2 == dt4Var.x || jm7Var != dt4Var.m) {
                ct4 a = dt4Var.a();
                a.w = wu3Var2;
                a.l = jm7Var;
                dt4Var = new dt4(a);
            }
            return super.q(dt4Var);
        }
        jm7Var = jm7Var2;
        if (wu3Var2 == dt4Var.x) {
        }
        ct4 a2 = dt4Var.a();
        a2.w = wu3Var2;
        a2.l = jm7Var;
        dt4Var = new dt4(a2);
        return super.q(dt4Var);
    }
}
