package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class bq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cq7 b;

    public bq7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq7Var.n = floatValue;
                View view = cq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - cq7Var.n);
                view.setScaleY(1.0f - cq7Var.n);
                cq7Var.c.setColorFilter(new PorterDuffColorFilter(hp2.f(cq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                cq7Var.a.invalidate();
                return;
        }
    }
}
