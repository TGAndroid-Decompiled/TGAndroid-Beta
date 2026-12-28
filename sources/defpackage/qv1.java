package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class qv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rv1 b;

    public qv1(rv1 rv1Var, byte b) {
        this.a = b;
        this.b = rv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = rv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = rv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = rv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
