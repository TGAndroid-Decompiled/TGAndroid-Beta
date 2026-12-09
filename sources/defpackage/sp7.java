package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class sp7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tp7 b;

    public sp7(tp7 tp7Var, byte b) {
        this.a = b;
        this.b = tp7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tp7 tp7Var = this.b;
        switch (b) {
            case 0:
                tp7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp7Var.n = floatValue;
                View view = tp7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - tp7Var.n);
                view.setScaleY(1.0f - tp7Var.n);
                tp7Var.c.setColorFilter(new PorterDuffColorFilter(vo2.f(tp7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                tp7Var.a.invalidate();
                return;
        }
    }
}
