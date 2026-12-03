package defpackage;

import android.util.Log;
public abstract class st4 {
    public static final rt4 a = rt4.a;

    public static rt4 a(as4 as4Var) {
        while (as4Var != null) {
            if (as4Var.t()) {
                as4Var.p();
            }
            as4Var = as4Var.N;
        }
        return a;
    }

    public static void b(it4 it4Var) {
        if (dt4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(it4Var.a.getClass().getName()), it4Var);
        }
    }

    public static final void c(as4 as4Var, String str) {
        str.getClass();
        b(new it4(as4Var, "Attempting to reuse fragment " + as4Var + " with previous ID " + str));
        a(as4Var).getClass();
    }
}
