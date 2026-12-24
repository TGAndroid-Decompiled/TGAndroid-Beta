package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ox1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final px1 b;

    public ox1(px1 px1Var, byte b) {
        this.a = b;
        this.b = px1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        px1 px1Var = this.b;
        switch (b) {
            case 0:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = px1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = px1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = px1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
