package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class ps1 extends ow1 {
    public final cw1 d;

    public ps1(cw1 cw1Var, Context context) {
        super(context);
        this.d = cw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cw1 cw1Var = this.d;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            os1Var.invalidate();
        }
        if (getVisibility() != 8) {
            cw1Var.G7(true);
            FrameLayout frameLayout = cw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            cw1Var.N7();
            cw1Var.P7();
            View view = cw1Var.fragmentView;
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
