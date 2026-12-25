package defpackage;

import java.util.ArrayList;
public final class de7 implements f57, q13 {
    public final ne7 a;

    public de7(ne7 ne7Var) {
        this.a = ne7Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        ne7 ne7Var = this.a;
        ne7Var.R = arrayList;
        ne7Var.M = null;
        ne7Var.E0 = null;
        ne7Var.y = null;
        ne7Var.H = null;
        ne7Var.N = null;
        ne7Var.U = null;
        ne7Var.Q = null;
        ne7Var.O = null;
        ne7Var.T = null;
        ne7Var.f();
        se7 se7Var = ne7Var.Z;
        ArrayList arrayList2 = ne7Var.R;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        se7Var.a(z);
    }
}
