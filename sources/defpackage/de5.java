package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class de5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final fe5 b;

    public de5(fe5 fe5Var, FrameLayout frameLayout) {
        this.b = fe5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        fe5 fe5Var = this.b;
        rh1 rh1Var = fe5Var.A0;
        if (rh1Var == null) {
            rh1Var = (rh1) fe5Var.B0(fe5Var.a0);
            fe5Var.A0 = rh1Var;
        }
        rh1Var.f.setOnClickListener(new uc5(this, (byte) 4));
    }
}
