package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ou1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pu1 b;

    public ou1(pu1 pu1Var, byte b) {
        this.a = b;
        this.b = pu1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pu1 pu1Var = this.b;
        switch (b) {
            case 0:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = pu1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = pu1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = pu1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
