package defpackage;

import android.content.SharedPreferences;
public final class l5 {
    public static volatile l5[] b = new l5[4];
    public int a;

    public static l5 a(int i) {
        l5 l5Var;
        l5 l5Var2 = b[i];
        if (l5Var2 == null) {
            synchronized (l5.class) {
                l5Var = b[i];
                if (l5Var == null) {
                    l5[] l5VarArr = b;
                    ?? obj = new Object();
                    obj.a = i;
                    l5VarArr[i] = obj;
                    l5Var = obj;
                }
            }
            return l5Var;
        }
        return l5Var2;
    }

    public final gg7 b() {
        return gg7.w1(this.a);
    }

    public final ws7 c() {
        return ws7.f(this.a);
    }

    public final SharedPreferences d() {
        return gg7.w1(this.a).c4;
    }

    public final zhf e() {
        return zhf.h(this.a);
    }
}
