package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class nx7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ox7 b;

    public nx7(ox7 ox7Var, byte b) {
        this.a = b;
        this.b = ox7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ox7 ox7Var = this.b;
        switch (b) {
            case 0:
                ox7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ox7Var.n = floatValue;
                View view = ox7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - ox7Var.n);
                view.setScaleY(1.0f - ox7Var.n);
                ox7Var.c.setColorFilter(new PorterDuffColorFilter(gr2.f(ox7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                ox7Var.a.invalidate();
                return;
        }
    }
}
