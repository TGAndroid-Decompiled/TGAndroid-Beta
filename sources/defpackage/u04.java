package defpackage;

import android.view.View;
public final class u04 implements View.OnFocusChangeListener {
    public final t34 a;

    public u04(t34 t34Var) {
        this.a = t34Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] F0 = hm.F0();
            t34 t34Var = this.a;
            t34Var.X0 = F0;
            iu6.d0(t34Var.d1).O(t34Var.X0, false);
        }
    }
}
