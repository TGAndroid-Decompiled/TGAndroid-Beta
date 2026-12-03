package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tv1 b;

    public sv1(tv1 tv1Var, byte b) {
        this.a = b;
        this.b = tv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tv1 tv1Var = this.b;
        switch (b) {
            case 0:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = tv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = tv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = tv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
