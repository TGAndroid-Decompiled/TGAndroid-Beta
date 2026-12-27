package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class hx1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ix1 b;

    public hx1(ix1 ix1Var, byte b) {
        this.a = b;
        this.b = ix1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ix1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = ix1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = ix1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
