package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class gk6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kk6 b;

    public gk6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kk6Var.d.setAlpha(floatValue);
                kk6Var.e.setAlpha(floatValue);
                kk6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = kk6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                kk6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kk6Var.f.setProgress(floatValue2);
                kk6Var.d.setAlpha(floatValue2);
                kk6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = kk6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
