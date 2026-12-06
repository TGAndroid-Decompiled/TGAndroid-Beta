package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class kg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final mg5 b;

    public kg5(mg5 mg5Var, FrameLayout frameLayout) {
        this.b = mg5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        mg5 mg5Var = this.b;
        wi1 wi1Var = mg5Var.A0;
        if (wi1Var == null) {
            wi1Var = (wi1) mg5Var.C0(mg5Var.a0);
            mg5Var.A0 = wi1Var;
        }
        wi1Var.f.setOnClickListener(new bf5(this, (byte) 4));
    }
}
