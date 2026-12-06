package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class sl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wl6 b;

    public sl6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl6Var.d.setAlpha(floatValue);
                wl6Var.e.setAlpha(floatValue);
                wl6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = wl6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                wl6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl6Var.f.setProgress(floatValue2);
                wl6Var.d.setAlpha(floatValue2);
                wl6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = wl6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
