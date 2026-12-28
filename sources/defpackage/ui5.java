package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class ui5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final wi5 b;

    public ui5(wi5 wi5Var, FrameLayout frameLayout) {
        this.b = wi5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        wi5 wi5Var = this.b;
        cj1 cj1Var = wi5Var.D0;
        if (cj1Var == null) {
            cj1Var = (cj1) wi5Var.K0(wi5Var.d0);
            wi5Var.D0 = cj1Var;
        }
        cj1Var.f.setOnClickListener(new s35(this, (byte) 9));
    }
}
