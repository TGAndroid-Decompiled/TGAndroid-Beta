package defpackage;

import android.view.View;
public final class a24 implements View.OnFocusChangeListener {
    public final y44 a;

    public a24(y44 y44Var) {
        this.a = y44Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = am.G0();
            y44 y44Var = this.a;
            y44Var.X0 = G0;
            rx6.d0(y44Var.d1).O(y44Var.X0, false);
        }
    }
}
