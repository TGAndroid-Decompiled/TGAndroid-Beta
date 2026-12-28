package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ss1 extends kw1 {
    public final yv1 d;

    public ss1(yv1 yv1Var, Context context) {
        super(context);
        this.d = yv1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yv1 yv1Var = this.d;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            rs1Var.invalidate();
        }
        if (getVisibility() != 8) {
            yv1Var.P7(true);
            FrameLayout frameLayout = yv1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            yv1Var.W7();
            yv1Var.Y7();
            View view = yv1Var.fragmentView;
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
