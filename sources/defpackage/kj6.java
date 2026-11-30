package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class kj6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oj6 b;

    public kj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oj6Var.d.setAlpha(floatValue);
                oj6Var.e.setAlpha(floatValue);
                oj6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = oj6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                oj6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oj6Var.f.setProgress(floatValue2);
                oj6Var.d.setAlpha(floatValue2);
                oj6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = oj6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
