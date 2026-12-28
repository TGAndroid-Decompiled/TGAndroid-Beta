package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class ao6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eo6 b;

    public ao6(eo6 eo6Var, byte b) {
        this.a = b;
        this.b = eo6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eo6 eo6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eo6Var.d.setAlpha(floatValue);
                eo6Var.e.setAlpha(floatValue);
                eo6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = eo6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                eo6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eo6Var.f.setProgress(floatValue2);
                eo6Var.d.setAlpha(floatValue2);
                eo6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = eo6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
