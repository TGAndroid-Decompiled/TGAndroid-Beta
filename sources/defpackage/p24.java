package defpackage;

import android.view.View;
public final class p24 implements View.OnFocusChangeListener {
    public final o54 a;

    public p24(o54 o54Var) {
        this.a = o54Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            o54 o54Var = this.a;
            o54Var.X0 = G0;
            py6.d0(o54Var.d1).O(o54Var.X0, false);
        }
    }
}
