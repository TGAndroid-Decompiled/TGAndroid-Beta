package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class fq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gq7 b;

    public fq7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq7Var.n = floatValue;
                View view = gq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - gq7Var.n);
                view.setScaleY(1.0f - gq7Var.n);
                gq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(gq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                gq7Var.a.invalidate();
                return;
        }
    }
}
