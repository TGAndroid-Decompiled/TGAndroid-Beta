package defpackage;

import android.view.View;
public final class s14 implements View.OnFocusChangeListener {
    public final r44 a;

    public s14(r44 r44Var) {
        this.a = r44Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = ol.G0();
            r44 r44Var = this.a;
            r44Var.X0 = G0;
            gw6.d0(r44Var.d1).O(r44Var.X0, false);
        }
    }
}
