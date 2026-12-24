package defpackage;

import android.content.SharedPreferences;
public final class k5 {
    public static volatile k5[] b = new k5[4];
    public int a;

    public static k5 a(int i) {
        k5 k5Var;
        k5 k5Var2 = b[i];
        if (k5Var2 == null) {
            synchronized (k5.class) {
                k5Var = b[i];
                if (k5Var == null) {
                    k5[] k5VarArr = b;
                    ?? obj = new Object();
                    obj.a = i;
                    k5VarArr[i] = obj;
                    k5Var = obj;
                }
            }
            return k5Var;
        }
        return k5Var2;
    }

    public final pk7 b() {
        return pk7.u1(this.a);
    }

    public final xw7 c() {
        return xw7.f(this.a);
    }

    public final SharedPreferences d() {
        return pk7.u1(this.a).Z3;
    }

    public final znc e() {
        return znc.h(this.a);
    }
}
