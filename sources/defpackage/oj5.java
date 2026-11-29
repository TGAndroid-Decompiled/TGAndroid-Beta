package defpackage;

import java.util.Map;
public final class oj5 extends rv9 {
    public final Map K;
    public ps3 L;

    public oj5(oz6 oz6Var, xs3 xs3Var, us3 us3Var, Map map) {
        super(oz6Var, xs3Var, us3Var);
        this.K = map;
    }

    @Override
    public final np4 q(np4 np4Var) {
        ps3 ps3Var;
        ps3 ps3Var2 = this.L;
        if (ps3Var2 == null) {
            ps3Var2 = np4Var.x;
        }
        if (ps3Var2 != null && (ps3Var = (ps3) this.K.get(ps3Var2.c)) != null) {
            ps3Var2 = ps3Var;
        }
        yh7 yh7Var = np4Var.m;
        yh7 yh7Var2 = null;
        if (yh7Var != null) {
            wh7[] wh7VarArr = yh7Var.a;
            int length = wh7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    wh7 wh7Var = wh7VarArr[i];
                    if ((wh7Var instanceof mp8) && "com.apple.streaming.transportStreamTimestamp".equals(((mp8) wh7Var).b)) {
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
                    wh7[] wh7VarArr2 = new wh7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            wh7VarArr2[i2 < i ? i2 : i2 - 1] = wh7VarArr[i2];
                        }
                    }
                    yh7Var2 = new yh7(wh7VarArr2);
                }
            }
            if (ps3Var2 == np4Var.x || yh7Var != np4Var.m) {
                mp4 a = np4Var.a();
                a.w = ps3Var2;
                a.l = yh7Var;
                np4Var = new np4(a);
            }
            return super.q(np4Var);
        }
        yh7Var = yh7Var2;
        if (ps3Var2 == np4Var.x) {
        }
        mp4 a2 = np4Var.a();
        a2.w = ps3Var2;
        a2.l = yh7Var;
        np4Var = new np4(a2);
        return super.q(np4Var);
    }
}
