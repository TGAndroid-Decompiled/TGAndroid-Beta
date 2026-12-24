package defpackage;

import java.util.ArrayList;
public final class se7 implements u57, s13 {
    public final cf7 a;

    public se7(cf7 cf7Var) {
        this.a = cf7Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        cf7 cf7Var = this.a;
        cf7Var.R = arrayList;
        cf7Var.M = null;
        cf7Var.E0 = null;
        cf7Var.y = null;
        cf7Var.H = null;
        cf7Var.N = null;
        cf7Var.U = null;
        cf7Var.Q = null;
        cf7Var.O = null;
        cf7Var.T = null;
        cf7Var.f();
        hf7 hf7Var = cf7Var.Z;
        ArrayList arrayList2 = cf7Var.R;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        hf7Var.a(z);
    }
}
