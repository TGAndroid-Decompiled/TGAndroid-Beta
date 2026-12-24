package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class mu1 extends ly1 {
    public final yx1 d;

    public mu1(yx1 yx1Var, Context context) {
        super(context);
        this.d = yx1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yx1 yx1Var = this.d;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            lu1Var.invalidate();
        }
        if (getVisibility() != 8) {
            yx1Var.M7(true);
            FrameLayout frameLayout = yx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            yx1Var.T7();
            yx1Var.V7();
            View view = yx1Var.fragmentView;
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
