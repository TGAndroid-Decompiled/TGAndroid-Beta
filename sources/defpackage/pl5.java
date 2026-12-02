package defpackage;

import java.util.Map;
public final class pl5 extends iy9 {
    public final Map K;
    public it3 L;

    public pl5(o17 o17Var, qt3 qt3Var, nt3 nt3Var, Map map) {
        super(o17Var, qt3Var, nt3Var);
        this.K = map;
    }

    @Override
    public final dr4 q(dr4 dr4Var) {
        it3 it3Var;
        it3 it3Var2 = this.L;
        if (it3Var2 == null) {
            it3Var2 = dr4Var.x;
        }
        if (it3Var2 != null && (it3Var = (it3) this.K.get(it3Var2.c)) != null) {
            it3Var2 = it3Var;
        }
        ak7 ak7Var = dr4Var.m;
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
            if (it3Var2 == dr4Var.x || ak7Var != dr4Var.m) {
                cr4 a = dr4Var.a();
                a.w = it3Var2;
                a.l = ak7Var;
                dr4Var = new dr4(a);
            }
            return super.q(dr4Var);
        }
        ak7Var = ak7Var2;
        if (it3Var2 == dr4Var.x) {
        }
        cr4 a2 = dr4Var.a();
        a2.w = it3Var2;
        a2.l = ak7Var;
        dr4Var = new dr4(a2);
        return super.q(dr4Var);
    }
}
