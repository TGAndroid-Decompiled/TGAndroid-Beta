package defpackage;

import java.util.Map;
public final class jo5 extends w2a {
    public final Map K;
    public xu3 L;

    public jo5(cl2 cl2Var, fv3 fv3Var, cv3 cv3Var, Map map) {
        super(cl2Var, fv3Var, cv3Var);
        this.K = map;
    }

    @Override
    public final et4 q(et4 et4Var) {
        xu3 xu3Var;
        xu3 xu3Var2 = this.L;
        if (xu3Var2 == null) {
            xu3Var2 = et4Var.x;
        }
        if (xu3Var2 != null && (xu3Var = (xu3) this.K.get(xu3Var2.c)) != null) {
            xu3Var2 = xu3Var;
        }
        on7 on7Var = et4Var.m;
        on7 on7Var2 = null;
        if (on7Var != null) {
            mn7[] mn7VarArr = on7Var.a;
            int length = mn7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    mn7 mn7Var = mn7VarArr[i];
                    if ((mn7Var instanceof gx8) && "com.apple.streaming.transportStreamTimestamp".equals(((gx8) mn7Var).b)) {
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
                    mn7[] mn7VarArr2 = new mn7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            mn7VarArr2[i2 < i ? i2 : i2 - 1] = mn7VarArr[i2];
                        }
                    }
                    on7Var2 = new on7(mn7VarArr2);
                }
            }
            if (xu3Var2 == et4Var.x || on7Var != et4Var.m) {
                dt4 a = et4Var.a();
                a.w = xu3Var2;
                a.l = on7Var;
                et4Var = new et4(a);
            }
            return super.q(et4Var);
        }
        on7Var = on7Var2;
        if (xu3Var2 == et4Var.x) {
        }
        dt4 a2 = et4Var.a();
        a2.w = xu3Var2;
        a2.l = on7Var;
        et4Var = new et4(a2);
        return super.q(et4Var);
    }
}
