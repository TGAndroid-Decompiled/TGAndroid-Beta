package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class os1 extends lw1 {
    public final zv1 d;

    public os1(zv1 zv1Var, Context context) {
        super(context);
        this.d = zv1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zv1 zv1Var = this.d;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            ns1Var.invalidate();
        }
        if (getVisibility() != 8) {
            zv1Var.H7(true);
            FrameLayout frameLayout = zv1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            zv1Var.O7();
            zv1Var.Q7();
            View view = zv1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i == 8 && (frameLayout = this.d.R) != null) {
            frameLayout.setTranslationY(0.0f);
        }
    }
}
