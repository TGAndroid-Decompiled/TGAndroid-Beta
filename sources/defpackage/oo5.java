package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class oo5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final qo5 b;

    public oo5(qo5 qo5Var, FrameLayout frameLayout) {
        this.b = qo5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        qo5 qo5Var = this.b;
        tk1 tk1Var = qo5Var.D0;
        if (tk1Var == null) {
            tk1Var = (tk1) qo5Var.K0(qo5Var.d0);
            qo5Var.D0 = tk1Var;
        }
        tk1Var.f.setOnClickListener(new e95(this, (byte) 8));
    }
}
