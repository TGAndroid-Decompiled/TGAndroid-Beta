package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class pt1 extends mx1 {
    public final zw1 d;

    public pt1(zw1 zw1Var, Context context) {
        super(context);
        this.d = zw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zw1 zw1Var = this.d;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            ot1Var.invalidate();
        }
        if (getVisibility() != 8) {
            zw1Var.K7(true);
            FrameLayout frameLayout = zw1Var.U;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            zw1Var.R7();
            zw1Var.T7();
            View view = zw1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i == 8 && (frameLayout = this.d.U) != null) {
            frameLayout.setTranslationY(0.0f);
        }
    }
}
