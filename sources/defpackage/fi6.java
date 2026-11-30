package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class fi6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ji6 b;

    public fi6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji6Var.d.setAlpha(floatValue);
                ji6Var.e.setAlpha(floatValue);
                ji6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = ji6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                ji6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji6Var.f.setProgress(floatValue2);
                ji6Var.d.setAlpha(floatValue2);
                ji6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = ji6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
