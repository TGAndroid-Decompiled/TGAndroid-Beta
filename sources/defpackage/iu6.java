package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class iu6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mu6 b;

    public iu6(mu6 mu6Var, byte b) {
        this.a = b;
        this.b = mu6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mu6Var.d.setAlpha(floatValue);
                mu6Var.e.setAlpha(floatValue);
                mu6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = mu6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                mu6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mu6Var.f.setProgress(floatValue2);
                mu6Var.d.setAlpha(floatValue2);
                mu6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = mu6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
