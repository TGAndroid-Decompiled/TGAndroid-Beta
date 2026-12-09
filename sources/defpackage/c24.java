package defpackage;

import android.view.View;
public final class c24 implements View.OnFocusChangeListener {
    public final a54 a;

    public c24(a54 a54Var) {
        this.a = a54Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            a54 a54Var = this.a;
            a54Var.X0 = G0;
            dy6.d0(a54Var.d1).O(a54Var.X0, false);
        }
    }
}
