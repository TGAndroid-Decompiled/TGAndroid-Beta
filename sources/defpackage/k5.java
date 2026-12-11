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

    public final li7 b() {
        return li7.s1(this.a);
    }

    public final ru7 c() {
        return ru7.f(this.a);
    }

    public final SharedPreferences d() {
        return li7.s1(this.a).Z3;
    }

    public final djc e() {
        return djc.h(this.a);
    }
}
