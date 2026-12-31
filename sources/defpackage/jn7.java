package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class jn7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kn7 b;

    public jn7(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kn7Var.n = floatValue;
                View view = kn7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kn7Var.n);
                view.setScaleY(1.0f - kn7Var.n);
                kn7Var.c.setColorFilter(new PorterDuffColorFilter(en2.f(kn7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kn7Var.a.invalidate();
                return;
        }
    }
}
