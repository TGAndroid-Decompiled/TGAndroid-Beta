package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class nl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl6 b;

    public nl6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl6Var.d.setAlpha(floatValue);
                rl6Var.e.setAlpha(floatValue);
                rl6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = rl6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                rl6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl6Var.f.setProgress(floatValue2);
                rl6Var.d.setAlpha(floatValue2);
                rl6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = rl6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
