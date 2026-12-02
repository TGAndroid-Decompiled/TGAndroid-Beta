package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class rv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sv1 b;

    public rv1(sv1 sv1Var, byte b) {
        this.a = b;
        this.b = sv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sv1 sv1Var = this.b;
        switch (b) {
            case 0:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = sv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = sv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
