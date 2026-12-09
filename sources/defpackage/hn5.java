package defpackage;

import java.util.Map;
public final class hn5 extends v0a {
    public final Map K;
    public st3 L;

    public hn5(j37 j37Var, au3 au3Var, xt3 xt3Var, Map map) {
        super(j37Var, au3Var, xt3Var);
        this.K = map;
    }

    @Override
    public final ur4 q(ur4 ur4Var) {
        st3 st3Var;
        st3 st3Var2 = this.L;
        if (st3Var2 == null) {
            st3Var2 = ur4Var.x;
        }
        if (st3Var2 != null && (st3Var = (st3) this.K.get(st3Var2.c)) != null) {
            st3Var2 = st3Var;
        }
        xl7 xl7Var = ur4Var.m;
        xl7 xl7Var2 = null;
        if (xl7Var != null) {
            vl7[] vl7VarArr = xl7Var.a;
            int length = vl7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    vl7 vl7Var = vl7VarArr[i];
                    if ((vl7Var instanceof bv8) && "com.apple.streaming.transportStreamTimestamp".equals(((bv8) vl7Var).b)) {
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
                    vl7[] vl7VarArr2 = new vl7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            vl7VarArr2[i2 < i ? i2 : i2 - 1] = vl7VarArr[i2];
                        }
                    }
                    xl7Var2 = new xl7(vl7VarArr2);
                }
            }
            if (st3Var2 == ur4Var.x || xl7Var != ur4Var.m) {
                tr4 a = ur4Var.a();
                a.w = st3Var2;
                a.l = xl7Var;
                ur4Var = new ur4(a);
            }
            return super.q(ur4Var);
        }
        xl7Var = xl7Var2;
        if (st3Var2 == ur4Var.x) {
        }
        tr4 a2 = ur4Var.a();
        a2.w = st3Var2;
        a2.l = xl7Var;
        ur4Var = new ur4(a2);
        return super.q(ur4Var);
    }
}
