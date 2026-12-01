package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class bs1 extends aw1 {
    public final ov1 d;

    public bs1(ov1 ov1Var, Context context) {
        super(context);
        this.d = ov1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ov1 ov1Var = this.d;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            as1Var.invalidate();
        }
        if (getVisibility() != 8) {
            ov1Var.G7(true);
            FrameLayout frameLayout = ov1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            ov1Var.N7();
            ov1Var.P7();
            View view = ov1Var.fragmentView;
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
