package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class jr7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kr7 b;

    public jr7(kr7 kr7Var, byte b) {
        this.a = b;
        this.b = kr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
                kr7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr7Var.n = floatValue;
                View view = kr7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kr7Var.n);
                view.setScaleY(1.0f - kr7Var.n);
                kr7Var.c.setColorFilter(new PorterDuffColorFilter(fp2.f(kr7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kr7Var.a.invalidate();
                return;
        }
    }
}
