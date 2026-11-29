package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class vd5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final xd5 b;

    public vd5(xd5 xd5Var, FrameLayout frameLayout) {
        this.b = xd5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        xd5 xd5Var = this.b;
        pi1 pi1Var = xd5Var.A0;
        if (pi1Var == null) {
            pi1Var = (pi1) xd5Var.C0(xd5Var.a0);
            xd5Var.A0 = pi1Var;
        }
        pi1Var.f.setOnClickListener(new fc5(this, (byte) 5));
    }
}
