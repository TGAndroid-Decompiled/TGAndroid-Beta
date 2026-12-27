package defpackage;

import android.util.Log;
public abstract class qz4 {
    public static final pz4 a = pz4.a;

    public static pz4 a(yx4 yx4Var) {
        while (yx4Var != null) {
            if (yx4Var.t()) {
                yx4Var.p();
            }
            yx4Var = yx4Var.Q;
        }
        return a;
    }

    public static void b(gz4 gz4Var) {
        if (bz4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(gz4Var.a.getClass().getName()), gz4Var);
        }
    }

    public static final void c(yx4 yx4Var, String str) {
        str.getClass();
        b(new gz4(yx4Var, "Attempting to reuse fragment " + yx4Var + " with previous ID " + str));
        a(yx4Var).getClass();
    }
}
