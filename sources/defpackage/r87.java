package defpackage;

import java.util.ArrayList;
public final class r87 implements rz6, iz2 {
    public final b97 a;

    public r87(b97 b97Var) {
        this.a = b97Var;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        boolean z;
        b97 b97Var = this.a;
        b97Var.O = arrayList;
        b97Var.J = null;
        b97Var.B0 = null;
        b97Var.y = null;
        b97Var.E = null;
        b97Var.K = null;
        b97Var.R = null;
        b97Var.N = null;
        b97Var.L = null;
        b97Var.Q = null;
        b97Var.f();
        g97 g97Var = b97Var.W;
        ArrayList arrayList2 = b97Var.O;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        g97Var.a(z);
    }
}
