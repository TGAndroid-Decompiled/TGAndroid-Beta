package defpackage;

import android.util.Log;
public abstract class dt4 {
    public static final ct4 a = ct4.a;

    public static ct4 a(mr4 mr4Var) {
        while (mr4Var != null) {
            if (mr4Var.t()) {
                mr4Var.p();
            }
            mr4Var = mr4Var.Q;
        }
        return a;
    }

    public static void b(ts4 ts4Var) {
        if (os4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ts4Var.a.getClass().getName()), ts4Var);
        }
    }

    public static final void c(mr4 mr4Var, String str) {
        str.getClass();
        b(new ts4(mr4Var, "Attempting to reuse fragment " + mr4Var + " with previous ID " + str));
        a(mr4Var).getClass();
    }
}
