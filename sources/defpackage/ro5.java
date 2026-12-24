package defpackage;

import java.util.Map;
public final class ro5 extends r3a {
    public final Map K;
    public iu3 L;

    public ro5(ue3 ue3Var, qu3 qu3Var, nu3 nu3Var, Map map) {
        super(ue3Var, qu3Var, nu3Var);
        this.K = map;
    }

    @Override
    public final is4 q(is4 is4Var) {
        iu3 iu3Var;
        iu3 iu3Var2 = this.L;
        if (iu3Var2 == null) {
            iu3Var2 = is4Var.x;
        }
        if (iu3Var2 != null && (iu3Var = (iu3) this.K.get(iu3Var2.c)) != null) {
            iu3Var2 = iu3Var;
        }
        pn7 pn7Var = is4Var.m;
        pn7 pn7Var2 = null;
        if (pn7Var != null) {
            nn7[] nn7VarArr = pn7Var.a;
            int length = nn7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    nn7 nn7Var = nn7VarArr[i];
                    if ((nn7Var instanceof ox8) && "com.apple.streaming.transportStreamTimestamp".equals(((ox8) nn7Var).b)) {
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
                    nn7[] nn7VarArr2 = new nn7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            nn7VarArr2[i2 < i ? i2 : i2 - 1] = nn7VarArr[i2];
                        }
                    }
                    pn7Var2 = new pn7(nn7VarArr2);
                }
            }
            if (iu3Var2 == is4Var.x || pn7Var != is4Var.m) {
                hs4 a = is4Var.a();
                a.w = iu3Var2;
                a.l = pn7Var;
                is4Var = new is4(a);
            }
            return super.q(is4Var);
        }
        pn7Var = pn7Var2;
        if (iu3Var2 == is4Var.x) {
        }
        hs4 a2 = is4Var.a();
        a2.w = iu3Var2;
        a2.l = pn7Var;
        is4Var = new is4(a2);
        return super.q(is4Var);
    }
}
