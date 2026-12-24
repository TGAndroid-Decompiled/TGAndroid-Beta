package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class rx7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sx7 b;

    public rx7(sx7 sx7Var, byte b) {
        this.a = b;
        this.b = sx7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                sx7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sx7Var.n = floatValue;
                View view = sx7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - sx7Var.n);
                view.setScaleY(1.0f - sx7Var.n);
                sx7Var.c.setColorFilter(new PorterDuffColorFilter(or2.f(sx7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                sx7Var.a.invalidate();
                return;
        }
    }
}
