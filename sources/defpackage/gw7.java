package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class gw7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hw7 b;

    public gw7(hw7 hw7Var, byte b) {
        this.a = b;
        this.b = hw7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw7 hw7Var = this.b;
        switch (b) {
            case 0:
                hw7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw7Var.n = floatValue;
                View view = hw7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - hw7Var.n);
                view.setScaleY(1.0f - hw7Var.n);
                hw7Var.c.setColorFilter(new PorterDuffColorFilter(lq2.f(hw7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                hw7Var.a.invalidate();
                return;
        }
    }
}
