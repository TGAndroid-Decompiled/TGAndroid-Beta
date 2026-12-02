package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class os1 extends nw1 {
    public final bw1 d;

    public os1(bw1 bw1Var, Context context) {
        super(context);
        this.d = bw1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bw1 bw1Var = this.d;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            ns1Var.invalidate();
        }
        if (getVisibility() != 8) {
            bw1Var.G7(true);
            FrameLayout frameLayout = bw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            bw1Var.N7();
            bw1Var.P7();
            View view = bw1Var.fragmentView;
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
