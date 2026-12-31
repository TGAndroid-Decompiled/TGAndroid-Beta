package defpackage;

import java.util.Map;
public final class fl5 extends yw9 {
    public final Map K;
    public ht3 L;

    public fl5(oh2 oh2Var, pt3 pt3Var, mt3 mt3Var, Map map) {
        super(oh2Var, pt3Var, mt3Var);
        this.K = map;
    }

    @Override
    public final qq4 q(qq4 qq4Var) {
        ht3 ht3Var;
        ht3 ht3Var2 = this.L;
        if (ht3Var2 == null) {
            ht3Var2 = qq4Var.x;
        }
        if (ht3Var2 != null && (ht3Var = (ht3) this.K.get(ht3Var2.c)) != null) {
            ht3Var2 = ht3Var;
        }
        ij7 ij7Var = qq4Var.m;
        ij7 ij7Var2 = null;
        if (ij7Var != null) {
            gj7[] gj7VarArr = ij7Var.a;
            int length = gj7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    gj7 gj7Var = gj7VarArr[i];
                    if ((gj7Var instanceof hs8) && "com.apple.streaming.transportStreamTimestamp".equals(((hs8) gj7Var).b)) {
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
                    gj7[] gj7VarArr2 = new gj7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            gj7VarArr2[i2 < i ? i2 : i2 - 1] = gj7VarArr[i2];
                        }
                    }
                    ij7Var2 = new ij7(gj7VarArr2);
                }
            }
            if (ht3Var2 == qq4Var.x || ij7Var != qq4Var.m) {
                pq4 a = qq4Var.a();
                a.w = ht3Var2;
                a.l = ij7Var;
                qq4Var = new qq4(a);
            }
            return super.q(qq4Var);
        }
        ij7Var = ij7Var2;
        if (ht3Var2 == qq4Var.x) {
        }
        pq4 a2 = qq4Var.a();
        a2.w = ht3Var2;
        a2.l = ij7Var;
        qq4Var = new qq4(a2);
        return super.q(qq4Var);
    }
}
