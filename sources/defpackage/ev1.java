package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ev1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fv1 b;

    public ev1(fv1 fv1Var, byte b) {
        this.a = b;
        this.b = fv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fv1 fv1Var = this.b;
        switch (b) {
            case 0:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = fv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = fv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = fv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
