package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ku1 extends jy1 {
    public final wx1 d;

    public ku1(wx1 wx1Var, Context context) {
        super(context);
        this.d = wx1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        wx1 wx1Var = this.d;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ju1Var.invalidate();
        }
        if (getVisibility() != 8) {
            wx1Var.M7(true);
            FrameLayout frameLayout = wx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            wx1Var.T7();
            wx1Var.V7();
            View view = wx1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i == 8 && (frameLayout = this.d.V) != null) {
            frameLayout.setTranslationY(0.0f);
        }
    }
}
