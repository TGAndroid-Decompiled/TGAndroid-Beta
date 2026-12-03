package defpackage;

import java.util.Map;
public final class ql5 extends iy9 {
    public final Map K;
    public jt3 L;

    public ql5(p17 p17Var, rt3 rt3Var, ot3 ot3Var, Map map) {
        super(p17Var, rt3Var, ot3Var);
        this.K = map;
    }

    @Override
    public final er4 q(er4 er4Var) {
        jt3 jt3Var;
        jt3 jt3Var2 = this.L;
        if (jt3Var2 == null) {
            jt3Var2 = er4Var.x;
        }
        if (jt3Var2 != null && (jt3Var = (jt3) this.K.get(jt3Var2.c)) != null) {
            jt3Var2 = jt3Var;
        }
        ak7 ak7Var = er4Var.m;
        ak7 ak7Var2 = null;
        if (ak7Var != null) {
            yj7[] yj7VarArr = ak7Var.a;
            int length = yj7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    yj7 yj7Var = yj7VarArr[i];
                    if ((yj7Var instanceof fs8) && "com.apple.streaming.transportStreamTimestamp".equals(((fs8) yj7Var).b)) {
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
                    yj7[] yj7VarArr2 = new yj7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            yj7VarArr2[i2 < i ? i2 : i2 - 1] = yj7VarArr[i2];
                        }
                    }
                    ak7Var2 = new ak7(yj7VarArr2);
                }
            }
            if (jt3Var2 == er4Var.x || ak7Var != er4Var.m) {
                dr4 a = er4Var.a();
                a.w = jt3Var2;
                a.l = ak7Var;
                er4Var = new er4(a);
            }
            return super.q(er4Var);
        }
        ak7Var = ak7Var2;
        if (jt3Var2 == er4Var.x) {
        }
        dr4 a2 = er4Var.a();
        a2.w = jt3Var2;
        a2.l = ak7Var;
        er4Var = new er4(a2);
        return super.q(er4Var);
    }
}
