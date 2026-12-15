package defpackage;

import java.util.Map;
public final class bo5 extends s1a {
    public final Map K;
    public eu3 L;

    public bo5(s37 s37Var, mu3 mu3Var, ju3 ju3Var, Map map) {
        super(s37Var, mu3Var, ju3Var);
        this.K = map;
    }

    @Override
    public final fs4 q(fs4 fs4Var) {
        eu3 eu3Var;
        eu3 eu3Var2 = this.L;
        if (eu3Var2 == null) {
            eu3Var2 = fs4Var.x;
        }
        if (eu3Var2 != null && (eu3Var = (eu3) this.K.get(eu3Var2.c)) != null) {
            eu3Var2 = eu3Var;
        }
        hm7 hm7Var = fs4Var.m;
        hm7 hm7Var2 = null;
        if (hm7Var != null) {
            fm7[] fm7VarArr = hm7Var.a;
            int length = fm7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    fm7 fm7Var = fm7VarArr[i];
                    if ((fm7Var instanceof sv8) && "com.apple.streaming.transportStreamTimestamp".equals(((sv8) fm7Var).b)) {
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
                    fm7[] fm7VarArr2 = new fm7[length - 1];
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 != i) {
                            fm7VarArr2[i2 < i ? i2 : i2 - 1] = fm7VarArr[i2];
                        }
                    }
                    hm7Var2 = new hm7(fm7VarArr2);
                }
            }
            if (eu3Var2 == fs4Var.x || hm7Var != fs4Var.m) {
                es4 a = fs4Var.a();
                a.w = eu3Var2;
                a.l = hm7Var;
                fs4Var = new fs4(a);
            }
            return super.q(fs4Var);
        }
        hm7Var = hm7Var2;
        if (eu3Var2 == fs4Var.x) {
        }
        es4 a2 = fs4Var.a();
        a2.w = eu3Var2;
        a2.l = hm7Var;
        fs4Var = new fs4(a2);
        return super.q(fs4Var);
    }
}
