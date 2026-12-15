package defpackage;

import android.view.View;
public final class n24 implements View.OnFocusChangeListener {
    public final m54 a;

    public n24(m54 m54Var) {
        this.a = m54Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            m54 m54Var = this.a;
            m54Var.X0 = G0;
            my6.d0(m54Var.d1).O(m54Var.X0, false);
        }
    }
}
