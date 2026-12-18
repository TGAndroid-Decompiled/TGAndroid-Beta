package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class pw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qw1 b;

    public pw1(qw1 qw1Var, byte b) {
        this.a = b;
        this.b = qw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qw1 qw1Var = this.b;
        switch (b) {
            case 0:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qw1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = qw1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = qw1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
