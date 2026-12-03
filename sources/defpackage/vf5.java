package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class vf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final xf5 b;

    public vf5(xf5 xf5Var, FrameLayout frameLayout) {
        this.b = xf5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        xf5 xf5Var = this.b;
        qi1 qi1Var = xf5Var.A0;
        if (qi1Var == null) {
            qi1Var = (qi1) xf5Var.C0(xf5Var.a0);
            xf5Var.A0 = qi1Var;
        }
        qi1Var.f.setOnClickListener(new me5(this, (byte) 4));
    }
}
