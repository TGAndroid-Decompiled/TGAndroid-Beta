package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class eq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fq7 b;

    public eq7(fq7 fq7Var, byte b) {
        this.a = b;
        this.b = fq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq7 fq7Var = this.b;
        switch (b) {
            case 0:
                fq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq7Var.n = floatValue;
                View view = fq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - fq7Var.n);
                view.setScaleY(1.0f - fq7Var.n);
                fq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(fq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                fq7Var.a.invalidate();
                return;
        }
    }
}
