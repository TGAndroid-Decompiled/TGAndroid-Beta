package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qs1 extends mw1 {
    public final zv1 d;

    public qs1(zv1 zv1Var, Context context) {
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
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            ps1Var.invalidate();
        }
        if (getVisibility() != 8) {
            zv1Var.E7(true);
            FrameLayout frameLayout = zv1Var.S;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            zv1Var.L7();
            zv1Var.N7();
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
        if (i == 8 && (frameLayout = this.d.S) != null) {
            frameLayout.setTranslationY(0.0f);
        }
    }
}
