package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class mx1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nx1 b;

    public mx1(nx1 nx1Var, byte b) {
        this.a = b;
        this.b = nx1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nx1 nx1Var = this.b;
        switch (b) {
            case 0:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = nx1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = nx1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = nx1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
