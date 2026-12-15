package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class vn6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zn6 b;

    public vn6(zn6 zn6Var, byte b) {
        this.a = b;
        this.b = zn6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn6Var.d.setAlpha(floatValue);
                zn6Var.e.setAlpha(floatValue);
                zn6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = zn6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                zn6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn6Var.f.setProgress(floatValue2);
                zn6Var.d.setAlpha(floatValue2);
                zn6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = zn6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
