package defpackage;

import android.util.Log;
public abstract class qt4 {
    public static final pt4 a = pt4.a;

    public static pt4 a(yr4 yr4Var) {
        while (yr4Var != null) {
            if (yr4Var.t()) {
                yr4Var.p();
            }
            yr4Var = yr4Var.N;
        }
        return a;
    }

    public static void b(gt4 gt4Var) {
        if (bt4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(gt4Var.a.getClass().getName()), gt4Var);
        }
    }

    public static final void c(yr4 yr4Var, String str) {
        str.getClass();
        b(new gt4(yr4Var, "Attempting to reuse fragment " + yr4Var + " with previous ID " + str));
        a(yr4Var).getClass();
    }
}
