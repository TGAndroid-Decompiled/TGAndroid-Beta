package defpackage;

import java.util.ArrayList;
public final class t87 implements wz6, ry2 {
    public final d97 a;

    public t87(d97 d97Var) {
        this.a = d97Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        d97 d97Var = this.a;
        d97Var.R = arrayList;
        d97Var.M = null;
        d97Var.E0 = null;
        d97Var.y = null;
        d97Var.H = null;
        d97Var.N = null;
        d97Var.U = null;
        d97Var.Q = null;
        d97Var.O = null;
        d97Var.T = null;
        d97Var.f();
        kf4 kf4Var = d97Var.Z;
        ArrayList arrayList2 = d97Var.R;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        kf4Var.O(z);
    }
}
