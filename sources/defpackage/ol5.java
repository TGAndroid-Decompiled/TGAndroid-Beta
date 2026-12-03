package defpackage;

import java.util.Map;
public final class ol5 extends hy9 {
    public final Map K;
    public it3 L;

    public ol5(n17 n17Var, qt3 qt3Var, nt3 nt3Var, Map map) {
        super(n17Var, qt3Var, nt3Var);
        this.K = map;
    }

    @Override
    public final cr4 q(cr4 cr4Var) {
        it3 it3Var;
        it3 it3Var2 = this.L;
        if (it3Var2 == null) {
            it3Var2 = cr4Var.x;
        }
        if (it3Var2 != null && (it3Var = (it3) this.K.get(it3Var2.c)) != null) {
            it3Var2 = it3Var;
        }
        zj7 zj7Var = cr4Var.m;
        zj7 zj7Var2 = null;
        if (zj7Var != null) {
            xj7[] xj7VarArr = zj7Var.a;
            int length = xj7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    xj7 xj7Var = xj7VarArr[i];
                    if ((xj7Var instanceof es8) && "com.apple.streaming.transportStreamTimestamp".equals(((es8) xj7Var).b)) {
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
                    xj7[] xj7VarArr2 = new xj7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            xj7VarArr2[i2 < i ? i2 : i2 - 1] = xj7VarArr[i2];
                        }
                    }
                    zj7Var2 = new zj7(xj7VarArr2);
                }
            }
            if (it3Var2 == cr4Var.x || zj7Var != cr4Var.m) {
                br4 a = cr4Var.a();
                a.w = it3Var2;
                a.l = zj7Var;
                cr4Var = new cr4(a);
            }
            return super.q(cr4Var);
        }
        zj7Var = zj7Var2;
        if (it3Var2 == cr4Var.x) {
        }
        br4 a2 = cr4Var.a();
        a2.w = it3Var2;
        a2.l = zj7Var;
        cr4Var = new cr4(a2);
        return super.q(cr4Var);
    }
}
