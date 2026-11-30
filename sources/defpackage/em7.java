package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class em7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fm7 b;

    public em7(fm7 fm7Var, byte b) {
        this.a = b;
        this.b = fm7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fm7 fm7Var = this.b;
        switch (b) {
            case 0:
                fm7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm7Var.n = floatValue;
                View view = fm7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - fm7Var.n);
                view.setScaleY(1.0f - fm7Var.n);
                fm7Var.c.setColorFilter(new PorterDuffColorFilter(fn2.f(fm7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                fm7Var.a.invalidate();
                return;
        }
    }
}
