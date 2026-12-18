package defpackage;

import android.util.Log;
public abstract class sy4 {
    public static final ry4 a = ry4.a;

    public static ry4 a(ax4 ax4Var) {
        while (ax4Var != null) {
            if (ax4Var.t()) {
                ax4Var.p();
            }
            ax4Var = ax4Var.Q;
        }
        return a;
    }

    public static void b(iy4 iy4Var) {
        if (dy4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(iy4Var.a.getClass().getName()), iy4Var);
        }
    }

    public static final void c(ax4 ax4Var, String str) {
        str.getClass();
        b(new iy4(ax4Var, "Attempting to reuse fragment " + ax4Var + " with previous ID " + str));
        a(ax4Var).getClass();
    }
}
