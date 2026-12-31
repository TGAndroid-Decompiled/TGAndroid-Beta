package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class el6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final il6 b;

    public el6(il6 il6Var, byte b) {
        this.a = b;
        this.b = il6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        il6 il6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il6Var.d.setAlpha(floatValue);
                il6Var.e.setAlpha(floatValue);
                il6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = il6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                il6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il6Var.f.setProgress(floatValue2);
                il6Var.d.setAlpha(floatValue2);
                il6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = il6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
