package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class mi5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final oi5 b;

    public mi5(oi5 oi5Var, FrameLayout frameLayout) {
        this.b = oi5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        oi5 oi5Var = this.b;
        bj1 bj1Var = oi5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) oi5Var.D0(oi5Var.a0);
            oi5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new rg5(this, (byte) 6));
    }
}
