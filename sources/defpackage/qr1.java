package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qr1 extends ov1 {
    public final cv1 d;

    public qr1(cv1 cv1Var, Context context) {
        super(context);
        this.d = cv1Var;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cv1 cv1Var = this.d;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            pr1Var.invalidate();
        }
        if (getVisibility() != 8) {
            cv1Var.G7(true);
            FrameLayout frameLayout = cv1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            cv1Var.N7();
            cv1Var.P7();
            View view = cv1Var.fragmentView;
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
