package defpackage;

import android.util.Log;
public abstract class uu4 {
    public static final tu4 a = tu4.a;

    public static tu4 a(bt4 bt4Var) {
        while (bt4Var != null) {
            if (bt4Var.t()) {
                bt4Var.p();
            }
            bt4Var = bt4Var.N;
        }
        return a;
    }

    public static void b(ku4 ku4Var) {
        if (fu4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ku4Var.a.getClass().getName()), ku4Var);
        }
    }

    public static final void c(bt4 bt4Var, String str) {
        str.getClass();
        b(new ku4(bt4Var, "Attempting to reuse fragment " + bt4Var + " with previous ID " + str));
        a(bt4Var).getClass();
    }
}
