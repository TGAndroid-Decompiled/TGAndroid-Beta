package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class lu6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pu6 b;

    public lu6(pu6 pu6Var, byte b) {
        this.a = b;
        this.b = pu6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pu6 pu6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu6Var.d.setAlpha(floatValue);
                pu6Var.e.setAlpha(floatValue);
                pu6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = pu6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                pu6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu6Var.f.setProgress(floatValue2);
                pu6Var.d.setAlpha(floatValue2);
                pu6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = pu6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
