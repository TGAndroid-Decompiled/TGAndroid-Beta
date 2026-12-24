package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class lo6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final po6 b;

    public lo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po6Var.d.setAlpha(floatValue);
                po6Var.e.setAlpha(floatValue);
                po6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = po6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                po6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po6Var.f.setProgress(floatValue2);
                po6Var.d.setAlpha(floatValue2);
                po6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = po6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
