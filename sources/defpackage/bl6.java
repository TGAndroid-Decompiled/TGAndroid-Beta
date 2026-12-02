package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class bl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fl6 b;

    public bl6(fl6 fl6Var, byte b) {
        this.a = b;
        this.b = fl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fl6 fl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fl6Var.d.setAlpha(floatValue);
                fl6Var.e.setAlpha(floatValue);
                fl6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = fl6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                fl6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fl6Var.f.setProgress(floatValue2);
                fl6Var.d.setAlpha(floatValue2);
                fl6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = fl6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
