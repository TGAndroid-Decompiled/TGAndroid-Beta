package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class cl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gl6 b;

    public cl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl6Var.d.setAlpha(floatValue);
                gl6Var.e.setAlpha(floatValue);
                gl6Var.f.setProgress(floatValue);
                FrameLayout frameLayout = gl6Var.x;
                frameLayout.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                frameLayout.setScaleX(f);
                frameLayout.setScaleY(f);
                return;
            default:
                gl6Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl6Var.f.setProgress(floatValue2);
                gl6Var.d.setAlpha(floatValue2);
                gl6Var.e.setAlpha(floatValue2);
                FrameLayout frameLayout2 = gl6Var.x;
                frameLayout2.setAlpha(floatValue2);
                float f2 = (floatValue2 * 0.5f) + 0.5f;
                frameLayout2.setScaleX(f2);
                frameLayout2.setScaleY(f2);
                return;
        }
    }
}
