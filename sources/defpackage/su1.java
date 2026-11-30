package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class su1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tu1 b;

    public su1(tu1 tu1Var, byte b) {
        this.a = b;
        this.b = tu1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tu1 tu1Var = this.b;
        switch (b) {
            case 0:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = tu1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = tu1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = tu1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
