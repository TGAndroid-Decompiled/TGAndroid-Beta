package defpackage;

import android.util.Log;
public abstract class bs4 {
    public static final as4 a = as4.a;

    public static as4 a(jq4 jq4Var) {
        while (jq4Var != null) {
            if (jq4Var.t()) {
                jq4Var.p();
            }
            jq4Var = jq4Var.N;
        }
        return a;
    }

    public static void b(rr4 rr4Var) {
        if (mr4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(rr4Var.a.getClass().getName()), rr4Var);
        }
    }

    public static final void c(jq4 jq4Var, String str) {
        str.getClass();
        b(new rr4(jq4Var, "Attempting to reuse fragment " + jq4Var + " with previous ID " + str));
        a(jq4Var).getClass();
    }
}
