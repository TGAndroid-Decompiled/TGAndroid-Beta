package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class or7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pr7 b;

    public or7(pr7 pr7Var, byte b) {
        this.a = b;
        this.b = pr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pr7 pr7Var = this.b;
        switch (b) {
            case 0:
                pr7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr7Var.n = floatValue;
                View view = pr7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - pr7Var.n);
                view.setScaleY(1.0f - pr7Var.n);
                pr7Var.c.setColorFilter(new PorterDuffColorFilter(so2.f(pr7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                pr7Var.a.invalidate();
                return;
        }
    }
}
