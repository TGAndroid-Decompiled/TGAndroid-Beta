package defpackage;

import java.util.Map;
public final class gn5 extends m0a {
    public final Map K;
    public qt3 L;

    public gn5(x27 x27Var, yt3 yt3Var, vt3 vt3Var, Map map) {
        super(x27Var, yt3Var, vt3Var);
        this.K = map;
    }

    @Override
    public final sr4 q(sr4 sr4Var) {
        qt3 qt3Var;
        qt3 qt3Var2 = this.L;
        if (qt3Var2 == null) {
            qt3Var2 = sr4Var.x;
        }
        if (qt3Var2 != null && (qt3Var = (qt3) this.K.get(qt3Var2.c)) != null) {
            qt3Var2 = qt3Var;
        }
        kl7 kl7Var = sr4Var.m;
        kl7 kl7Var2 = null;
        if (kl7Var != null) {
            il7[] il7VarArr = kl7Var.a;
            int length = il7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    il7 il7Var = il7VarArr[i];
                    if ((il7Var instanceof su8) && "com.apple.streaming.transportStreamTimestamp".equals(((su8) il7Var).b)) {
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
                    il7[] il7VarArr2 = new il7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            il7VarArr2[i2 < i ? i2 : i2 - 1] = il7VarArr[i2];
                        }
                    }
                    kl7Var2 = new kl7(il7VarArr2);
                }
            }
            if (qt3Var2 == sr4Var.x || kl7Var != sr4Var.m) {
                rr4 a = sr4Var.a();
                a.w = qt3Var2;
                a.l = kl7Var;
                sr4Var = new sr4(a);
            }
            return super.q(sr4Var);
        }
        kl7Var = kl7Var2;
        if (qt3Var2 == sr4Var.x) {
        }
        rr4 a2 = sr4Var.a();
        a2.w = qt3Var2;
        a2.l = kl7Var;
        sr4Var = new sr4(a2);
        return super.q(sr4Var);
    }
}
