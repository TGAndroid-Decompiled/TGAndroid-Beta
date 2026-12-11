package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class fp7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gp7 b;

    public fp7(gp7 gp7Var, byte b) {
        this.a = b;
        this.b = gp7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gp7 gp7Var = this.b;
        switch (b) {
            case 0:
                gp7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gp7Var.n = floatValue;
                View view = gp7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - gp7Var.n);
                view.setScaleY(1.0f - gp7Var.n);
                gp7Var.c.setColorFilter(new PorterDuffColorFilter(vo2.f(gp7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                gp7Var.a.invalidate();
                return;
        }
    }
}
