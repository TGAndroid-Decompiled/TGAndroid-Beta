package defpackage;

import android.util.Log;
public abstract class qv4 {
    public static final pv4 a = pv4.a;

    public static pv4 a(zt4 zt4Var) {
        while (zt4Var != null) {
            if (zt4Var.t()) {
                zt4Var.p();
            }
            zt4Var = zt4Var.Q;
        }
        return a;
    }

    public static void b(gv4 gv4Var) {
        if (bv4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(gv4Var.a.getClass().getName()), gv4Var);
        }
    }

    public static final void c(zt4 zt4Var, String str) {
        str.getClass();
        b(new gv4(zt4Var, "Attempting to reuse fragment " + zt4Var + " with previous ID " + str));
        a(zt4Var).getClass();
    }
}
