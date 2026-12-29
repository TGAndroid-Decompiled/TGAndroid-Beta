package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class vo6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zo6 b;

    public vo6(zo6 zo6Var, byte b) {
        this.a = b;
        this.b = zo6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zo6 zo6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo6Var.d.setAlpha(floatValue);
                zo6Var.e.setAlpha(floatValue);
                zo6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = zo6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                zo6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo6Var.f.setProgress(floatValue2);
                zo6Var.d.setAlpha(floatValue2);
                zo6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = zo6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
