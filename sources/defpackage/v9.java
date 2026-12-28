package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class v9 implements aa6 {
    public final String a;
    public final s9 b;
    public final u9 c;
    public final fs2 d;

    public v9(fs2 fs2Var, String str, s9 s9Var, u9 u9Var) {
        this.d = fs2Var;
        this.a = str;
        this.b = s9Var;
        this.c = u9Var;
    }

    @Override
    public final void b(da6 da6Var, t96 t96Var) {
        boolean equals = t96.ON_START.equals(t96Var);
        String str = this.a;
        fs2 fs2Var = this.d;
        if (equals) {
            HashMap hashMap = fs2Var.e;
            Bundle bundle = fs2Var.g;
            HashMap hashMap2 = fs2Var.f;
            s9 s9Var = this.b;
            u9 u9Var = this.c;
            hashMap.put(str, new x9(s9Var, u9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                s9Var.v(obj);
            }
            r9 r9Var = (r9) bundle.getParcelable(str);
            if (r9Var != null) {
                bundle.remove(str);
                s9Var.v(u9Var.a(r9Var.b, r9Var.a));
            }
        } else if (t96.ON_STOP.equals(t96Var)) {
            fs2Var.e.remove(str);
        } else if (t96.ON_DESTROY.equals(t96Var)) {
            fs2Var.e(str);
        }
    }
}
