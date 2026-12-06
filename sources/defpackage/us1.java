package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class us1 extends sw1 {
    public final gw1 d;

    public us1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gw1 gw1Var = this.d;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            ts1Var.invalidate();
        }
        if (getVisibility() != 8) {
            gw1Var.G7(true);
            FrameLayout frameLayout = gw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            gw1Var.N7();
            gw1Var.P7();
            View view = gw1Var.fragmentView;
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
