package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class et6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final it6 b;

    public et6(it6 it6Var, byte b) {
        this.a = b;
        this.b = it6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        it6 it6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it6Var.d.setAlpha(floatValue);
                it6Var.e.setAlpha(floatValue);
                it6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = it6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                it6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it6Var.f.setProgress(floatValue2);
                it6Var.d.setAlpha(floatValue2);
                it6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = it6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
