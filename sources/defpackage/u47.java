package defpackage;

import java.util.ArrayList;
public final class u47 implements zv6, cx2 {
    public final d57 a;

    public u47(d57 d57Var) {
        this.a = d57Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        d57 d57Var = this.a;
        d57Var.R = arrayList;
        d57Var.M = null;
        d57Var.E0 = null;
        d57Var.y = null;
        d57Var.H = null;
        d57Var.N = null;
        d57Var.U = null;
        d57Var.Q = null;
        d57Var.O = null;
        d57Var.T = null;
        d57Var.f();
        nw3 nw3Var = d57Var.Z;
        ArrayList arrayList2 = d57Var.R;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        nw3Var.T(z);
    }
}
