package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class u9 implements d76 {
    public final String a;
    public final r9 b;
    public final t9 c;
    public final as2 d;

    public u9(as2 as2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = as2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override
    public final void b(g76 g76Var, w66 w66Var) {
        boolean equals = w66.ON_START.equals(w66Var);
        String str = this.a;
        as2 as2Var = this.d;
        if (equals) {
            HashMap hashMap = as2Var.e;
            Bundle bundle = as2Var.g;
            HashMap hashMap2 = as2Var.f;
            r9 r9Var = this.b;
            t9 t9Var = this.c;
            hashMap.put(str, new w9(r9Var, t9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                r9Var.h(obj);
            }
            q9 q9Var = (q9) bundle.getParcelable(str);
            if (q9Var != null) {
                bundle.remove(str);
                r9Var.h(t9Var.a(q9Var.b, q9Var.a));
            }
        } else if (w66.ON_STOP.equals(w66Var)) {
            as2Var.e.remove(str);
        } else if (w66.ON_DESTROY.equals(w66Var)) {
            as2Var.e(str);
        }
    }
}
