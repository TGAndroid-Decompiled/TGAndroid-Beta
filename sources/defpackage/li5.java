package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class li5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final ni5 b;

    public li5(ni5 ni5Var, FrameLayout frameLayout) {
        this.b = ni5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ni5 ni5Var = this.b;
        bj1 bj1Var = ni5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) ni5Var.D0(ni5Var.a0);
            ni5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new qg5(this, (byte) 6));
    }
}
