package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class ou6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final su6 b;

    public ou6(su6 su6Var, byte b) {
        this.a = b;
        this.b = su6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        su6 su6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su6Var.d.setAlpha(floatValue);
                su6Var.e.setAlpha(floatValue);
                su6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = su6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                su6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su6Var.f.setProgress(floatValue2);
                su6Var.d.setAlpha(floatValue2);
                su6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = su6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
