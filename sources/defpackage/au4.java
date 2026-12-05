package defpackage;

import android.util.Log;
public abstract class au4 {
    public static final zt4 a = zt4.a;

    public static zt4 a(is4 is4Var) {
        while (is4Var != null) {
            if (is4Var.t()) {
                is4Var.p();
            }
            is4Var = is4Var.N;
        }
        return a;
    }

    public static void b(qt4 qt4Var) {
        if (lt4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(qt4Var.a.getClass().getName()), qt4Var);
        }
    }

    public static final void c(is4 is4Var, String str) {
        str.getClass();
        b(new qt4(is4Var, "Attempting to reuse fragment " + is4Var + " with previous ID " + str));
        a(is4Var).getClass();
    }
}
