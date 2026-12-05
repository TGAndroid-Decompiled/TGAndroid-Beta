package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class u9 implements m76 {
    public final String a;
    public final s9 b;
    public final t9 c;
    public final as2 d;

    public u9(as2 as2Var, String str, s9 s9Var, t9 t9Var) {
        this.d = as2Var;
        this.a = str;
        this.b = s9Var;
        this.c = t9Var;
    }

    @Override
    public final void b(p76 p76Var, f76 f76Var) {
        boolean equals = f76.ON_START.equals(f76Var);
        String str = this.a;
        as2 as2Var = this.d;
        if (equals) {
            HashMap hashMap = as2Var.e;
            Bundle bundle = as2Var.g;
            HashMap hashMap2 = as2Var.f;
            s9 s9Var = this.b;
            t9 t9Var = this.c;
            hashMap.put(str, new w9(s9Var, t9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                s9Var.k(obj);
            }
            r9 r9Var = (r9) bundle.getParcelable(str);
            if (r9Var != null) {
                bundle.remove(str);
                s9Var.k(t9Var.a(r9Var.b, r9Var.a));
            }
        } else if (f76.ON_STOP.equals(f76Var)) {
            as2Var.e.remove(str);
        } else if (f76.ON_DESTROY.equals(f76Var)) {
            as2Var.e(str);
        }
    }
}
