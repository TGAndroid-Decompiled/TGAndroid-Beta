package defpackage;

import android.view.View;
public final class b04 implements View.OnFocusChangeListener {
    public final a34 a;

    public b04(a34 a34Var) {
        this.a = a34Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = hl.G0();
            a34 a34Var = this.a;
            a34Var.X0 = G0;
            qu6.d0(a34Var.d1).O(a34Var.X0, false);
        }
    }
}
