package defpackage;

import android.util.Log;
public abstract class rt4 {
    public static final qt4 a = qt4.a;

    public static qt4 a(zr4 zr4Var) {
        while (zr4Var != null) {
            if (zr4Var.t()) {
                zr4Var.p();
            }
            zr4Var = zr4Var.N;
        }
        return a;
    }

    public static void b(ht4 ht4Var) {
        if (ct4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ht4Var.a.getClass().getName()), ht4Var);
        }
    }

    public static final void c(zr4 zr4Var, String str) {
        str.getClass();
        b(new ht4(zr4Var, "Attempting to reuse fragment " + zr4Var + " with previous ID " + str));
        a(zr4Var).getClass();
    }
}
