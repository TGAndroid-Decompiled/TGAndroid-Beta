package defpackage;

import android.view.View;
public final class t14 implements View.OnFocusChangeListener {
    public final s44 a;

    public t14(s44 s44Var) {
        this.a = s44Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = pl.G0();
            s44 s44Var = this.a;
            s44Var.X0 = G0;
            iw6.d0(s44Var.d1).O(s44Var.X0, false);
        }
    }
}
