package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class cj6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gj6 b;

    public cj6(gj6 gj6Var, byte b) {
        this.a = b;
        this.b = gj6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gj6 gj6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj6Var.d.setAlpha(floatValue);
                gj6Var.e.setAlpha(floatValue);
                gj6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = gj6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                gj6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj6Var.f.setProgress(floatValue2);
                gj6Var.d.setAlpha(floatValue2);
                gj6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = gj6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
