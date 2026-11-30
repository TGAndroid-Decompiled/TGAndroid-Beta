package defpackage;

import java.util.Map;
public final class ti5 extends hv9 {
    public final Map K;
    public rr3 L;

    public ti5(vy6 vy6Var, zr3 zr3Var, wr3 wr3Var, Map map) {
        super(vy6Var, zr3Var, wr3Var);
        this.K = map;
    }

    @Override
    public final ip4 q(ip4 ip4Var) {
        rr3 rr3Var;
        rr3 rr3Var2 = this.L;
        if (rr3Var2 == null) {
            rr3Var2 = ip4Var.x;
        }
        if (rr3Var2 != null && (rr3Var = (rr3) this.K.get(rr3Var2.c)) != null) {
            rr3Var2 = rr3Var;
        }
        ch7 ch7Var = ip4Var.m;
        ch7 ch7Var2 = null;
        if (ch7Var != null) {
            ah7[] ah7VarArr = ch7Var.a;
            int length = ah7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ah7 ah7Var = ah7VarArr[i];
                    if ((ah7Var instanceof dp8) && "com.apple.streaming.transportStreamTimestamp".equals(((dp8) ah7Var).b)) {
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
                    ah7[] ah7VarArr2 = new ah7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            ah7VarArr2[i2 < i ? i2 : i2 - 1] = ah7VarArr[i2];
                        }
                    }
                    ch7Var2 = new ch7(ah7VarArr2);
                }
            }
            if (rr3Var2 == ip4Var.x || ch7Var != ip4Var.m) {
                hp4 a = ip4Var.a();
                a.w = rr3Var2;
                a.l = ch7Var;
                ip4Var = new ip4(a);
            }
            return super.q(ip4Var);
        }
        ch7Var = ch7Var2;
        if (rr3Var2 == ip4Var.x) {
        }
        hp4 a2 = ip4Var.a();
        a2.w = rr3Var2;
        a2.l = ch7Var;
        ip4Var = new ip4(a2);
        return super.q(ip4Var);
    }
}
