package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class al6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final el6 b;

    public al6(el6 el6Var, byte b) {
        this.a = b;
        this.b = el6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        el6 el6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el6Var.d.setAlpha(floatValue);
                el6Var.e.setAlpha(floatValue);
                el6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = el6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                el6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el6Var.f.setProgress(floatValue2);
                el6Var.d.setAlpha(floatValue2);
                el6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = el6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
