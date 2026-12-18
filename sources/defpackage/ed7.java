package defpackage;

import java.util.ArrayList;
public final class ed7 implements i47, q03 {
    public final pd7 a;

    public ed7(pd7 pd7Var) {
        this.a = pd7Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        pd7 pd7Var = this.a;
        pd7Var.R = arrayList;
        pd7Var.M = null;
        pd7Var.E0 = null;
        pd7Var.y = null;
        pd7Var.H = null;
        pd7Var.N = null;
        pd7Var.U = null;
        pd7Var.Q = null;
        pd7Var.O = null;
        pd7Var.T = null;
        pd7Var.f();
        ud7 ud7Var = pd7Var.Z;
        ArrayList arrayList2 = pd7Var.R;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ud7Var.a(z);
    }
}
