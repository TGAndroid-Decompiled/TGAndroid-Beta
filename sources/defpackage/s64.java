package defpackage;

import android.view.View;
public final class s64 implements View.OnFocusChangeListener {
    public final p94 a;

    public s64(p94 p94Var) {
        this.a = p94Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = cn.H0();
            p94 p94Var = this.a;
            p94Var.a1 = H0;
            x57.e0(p94Var.g1).P(p94Var.a1, false);
        }
    }
}
