package defpackage;

import java.util.Map;
public final class uk5 extends sx9 {
    public final Map K;
    public os3 L;

    public uk5(u07 u07Var, ws3 ws3Var, ts3 ts3Var, Map map) {
        super(u07Var, ws3Var, ts3Var);
        this.K = map;
    }

    @Override
    public final jq4 q(jq4 jq4Var) {
        os3 os3Var;
        os3 os3Var2 = this.L;
        if (os3Var2 == null) {
            os3Var2 = jq4Var.x;
        }
        if (os3Var2 != null && (os3Var = (os3) this.K.get(os3Var2.c)) != null) {
            os3Var2 = os3Var;
        }
        gj7 gj7Var = jq4Var.m;
        gj7 gj7Var2 = null;
        if (gj7Var != null) {
            ej7[] ej7VarArr = gj7Var.a;
            int length = ej7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ej7 ej7Var = ej7VarArr[i];
                    if ((ej7Var instanceof qr8) && "com.apple.streaming.transportStreamTimestamp".equals(((qr8) ej7Var).b)) {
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
            if (os3Var2 == jq4Var.x || gj7Var != jq4Var.m) {
                iq4 a = jq4Var.a();
                a.w = os3Var2;
                a.l = gj7Var;
                jq4Var = new jq4(a);
            }
            return super.q(jq4Var);
        }
        gj7Var = gj7Var2;
        if (os3Var2 == jq4Var.x) {
        }
        iq4 a2 = jq4Var.a();
        a2.w = os3Var2;
        a2.l = gj7Var;
        jq4Var = new jq4(a2);
        return super.q(jq4Var);
    }
}
