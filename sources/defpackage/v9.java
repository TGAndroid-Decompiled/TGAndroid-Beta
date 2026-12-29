package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class v9 implements ea6 {
    public final String a;
    public final s9 b;
    public final u9 c;
    public final gs2 d;

    public v9(gs2 gs2Var, String str, s9 s9Var, u9 u9Var) {
        this.d = gs2Var;
        this.a = str;
        this.b = s9Var;
        this.c = u9Var;
    }

    @Override
    public final void b(ha6 ha6Var, x96 x96Var) {
        boolean equals = x96.ON_START.equals(x96Var);
        String str = this.a;
        gs2 gs2Var = this.d;
        if (equals) {
            HashMap hashMap = gs2Var.e;
            Bundle bundle = gs2Var.g;
            HashMap hashMap2 = gs2Var.f;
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
        } else if (x96.ON_STOP.equals(x96Var)) {
            gs2Var.e.remove(str);
        } else if (x96.ON_DESTROY.equals(x96Var)) {
            gs2Var.e(str);
        }
    }
}
