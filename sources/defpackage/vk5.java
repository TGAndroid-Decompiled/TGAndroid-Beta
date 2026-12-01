package defpackage;

import java.util.Map;
public final class vk5 extends rx9 {
    public final Map K;
    public ps3 L;

    public vk5(v07 v07Var, xs3 xs3Var, us3 us3Var, Map map) {
        super(v07Var, xs3Var, us3Var);
        this.K = map;
    }

    @Override
    public final kq4 q(kq4 kq4Var) {
        ps3 ps3Var;
        ps3 ps3Var2 = this.L;
        if (ps3Var2 == null) {
            ps3Var2 = kq4Var.x;
        }
        if (ps3Var2 != null && (ps3Var = (ps3) this.K.get(ps3Var2.c)) != null) {
            ps3Var2 = ps3Var;
        }
        gj7 gj7Var = kq4Var.m;
        gj7 gj7Var2 = null;
        if (gj7Var != null) {
            ej7[] ej7VarArr = gj7Var.a;
            int length = ej7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ej7 ej7Var = ej7VarArr[i];
                    if ((ej7Var instanceof pr8) && "com.apple.streaming.transportStreamTimestamp".equals(((pr8) ej7Var).b)) {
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
                    ej7[] ej7VarArr2 = new ej7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            ej7VarArr2[i2 < i ? i2 : i2 - 1] = ej7VarArr[i2];
                        }
                    }
                    gj7Var2 = new gj7(ej7VarArr2);
                }
            }
            if (ps3Var2 == kq4Var.x || gj7Var != kq4Var.m) {
                jq4 a = kq4Var.a();
                a.w = ps3Var2;
                a.l = gj7Var;
                kq4Var = new kq4(a);
            }
            return super.q(kq4Var);
        }
        gj7Var = gj7Var2;
        if (ps3Var2 == kq4Var.x) {
        }
        jq4 a2 = kq4Var.a();
        a2.w = ps3Var2;
        a2.l = gj7Var;
        kq4Var = new kq4(a2);
        return super.q(kq4Var);
    }
}
