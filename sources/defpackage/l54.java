package defpackage;

import android.view.View;
public final class l54 implements View.OnFocusChangeListener {
    public final i84 a;

    public l54(i84 i84Var) {
        this.a = i84Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = cm.G0();
            i84 i84Var = this.a;
            i84Var.a1 = G0;
            l47.d0(i84Var.g1).O(i84Var.a1, false);
        }
    }
}
