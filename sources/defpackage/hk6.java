package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class hk6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lk6 b;

    public hk6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lk6Var.d.setAlpha(floatValue);
                lk6Var.e.setAlpha(floatValue);
                lk6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = lk6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                lk6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lk6Var.f.setProgress(floatValue2);
                lk6Var.d.setAlpha(floatValue2);
                lk6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = lk6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
