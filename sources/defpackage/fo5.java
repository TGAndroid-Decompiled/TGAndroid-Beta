package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class fo5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final ho5 b;

    public fo5(ho5 ho5Var, FrameLayout frameLayout) {
        this.b = ho5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ho5 ho5Var = this.b;
        nk1 nk1Var = ho5Var.D0;
        if (nk1Var == null) {
            nk1Var = (nk1) ho5Var.K0(ho5Var.d0);
            ho5Var.D0 = nk1Var;
        }
        nk1Var.f.setOnClickListener(new t75(this, (byte) 9));
    }
}
