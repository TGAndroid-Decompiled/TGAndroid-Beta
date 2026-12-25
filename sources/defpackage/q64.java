package defpackage;

import android.view.View;
public final class q64 implements View.OnFocusChangeListener {
    public final n94 a;

    public q64(n94 n94Var) {
        this.a = n94Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = cn.H0();
            n94 n94Var = this.a;
            n94Var.a1 = H0;
            i57.e0(n94Var.g1).P(n94Var.a1, false);
        }
    }
}
