package defpackage;

import android.util.Log;
public abstract class ju4 {
    public static final iu4 a = iu4.a;

    public static iu4 a(qs4 qs4Var) {
        while (qs4Var != null) {
            if (qs4Var.t()) {
                qs4Var.p();
            }
            qs4Var = qs4Var.N;
        }
        return a;
    }

    public static void b(zt4 zt4Var) {
        if (ut4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(zt4Var.a.getClass().getName()), zt4Var);
        }
    }

    public static final void c(qs4 qs4Var, String str) {
        str.getClass();
        b(new zt4(qs4Var, "Attempting to reuse fragment " + qs4Var + " with previous ID " + str));
        a(qs4Var).getClass();
    }
}
