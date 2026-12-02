package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class u9 implements c76 {
    public final String a;
    public final r9 b;
    public final t9 c;
    public final zr2 d;

    public u9(zr2 zr2Var, String str, r9 r9Var, t9 t9Var) {
        this.d = zr2Var;
        this.a = str;
        this.b = r9Var;
        this.c = t9Var;
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        boolean equals = v66.ON_START.equals(v66Var);
        String str = this.a;
        zr2 zr2Var = this.d;
        if (equals) {
            HashMap hashMap = zr2Var.e;
            Bundle bundle = zr2Var.g;
            HashMap hashMap2 = zr2Var.f;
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
        } else if (v66.ON_STOP.equals(v66Var)) {
            zr2Var.e.remove(str);
        } else if (v66.ON_DESTROY.equals(v66Var)) {
            zr2Var.e(str);
        }
    }
}
