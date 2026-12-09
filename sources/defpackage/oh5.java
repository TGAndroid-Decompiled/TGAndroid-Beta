package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class oh5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final qh5 b;

    public oh5(qh5 qh5Var, FrameLayout frameLayout) {
        this.b = qh5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        qh5 qh5Var = this.b;
        aj1 aj1Var = qh5Var.A0;
        if (aj1Var == null) {
            aj1Var = (aj1) qh5Var.C0(qh5Var.a0);
            qh5Var.A0 = aj1Var;
        }
        aj1Var.f.setOnClickListener(new tf5(this, (byte) 6));
    }
}
