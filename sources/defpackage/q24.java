package defpackage;

import android.view.View;
public final class q24 implements View.OnFocusChangeListener {
    public final p54 a;

    public q24(p54 p54Var) {
        this.a = p54Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            p54 p54Var = this.a;
            p54Var.X0 = G0;
            qy6.d0(p54Var.d1).O(p54Var.X0, false);
        }
    }
}
