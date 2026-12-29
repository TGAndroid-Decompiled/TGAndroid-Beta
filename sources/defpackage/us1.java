package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class us1 extends kw1 {
    public final yv1 d;

    public us1(yv1 yv1Var, Context context) {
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
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            ts1Var.invalidate();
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
