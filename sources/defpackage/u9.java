package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class u9 implements k56 {
    public final String a;
    public final r9 b;
    public final t9 c;
    public final tq2 d;

    public u9(tq2 tq2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = tq2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        boolean equals = d56.ON_START.equals(d56Var);
        String str = this.a;
        tq2 tq2Var = this.d;
        if (equals) {
            HashMap hashMap = tq2Var.e;
            Bundle bundle = tq2Var.g;
            HashMap hashMap2 = tq2Var.f;
            r9 r9Var = this.b;
            t9 t9Var = this.c;
            hashMap.put(str, new w9(r9Var, t9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                r9Var.k(obj);
            }
            q9 q9Var = (q9) bundle.getParcelable(str);
            if (q9Var != null) {
                bundle.remove(str);
                r9Var.k(t9Var.a(q9Var.b, q9Var.a));
            }
        } else if (d56.ON_STOP.equals(d56Var)) {
            tq2Var.e.remove(str);
        } else if (d56.ON_DESTROY.equals(d56Var)) {
            tq2Var.e(str);
        }
    }
}
