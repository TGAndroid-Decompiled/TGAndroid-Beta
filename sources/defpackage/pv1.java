package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class pv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qv1 b;

    public pv1(qv1 qv1Var, byte b) {
        this.a = b;
        this.b = qv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = qv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = qv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
