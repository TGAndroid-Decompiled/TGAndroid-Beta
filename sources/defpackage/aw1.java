package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class aw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bw1 b;

    public aw1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = bw1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                bw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = bw1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                bw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = bw1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }
}
