package defpackage;

import android.view.View;
public final class p24 implements View.OnFocusChangeListener {
    public final n54 a;

    public p24(n54 n54Var) {
        this.a = n54Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = bm.H0();
            n54 n54Var = this.a;
            n54Var.X0 = H0;
            uz6.e0(n54Var.d1).P(n54Var.X0, false);
        }
    }
}
