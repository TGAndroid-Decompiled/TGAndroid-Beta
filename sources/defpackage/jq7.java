package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class jq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kq7 b;

    public jq7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kq7Var.n = floatValue;
                View view = kq7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - kq7Var.n);
                view.setScaleY(1.0f - kq7Var.n);
                kq7Var.c.setColorFilter(new PorterDuffColorFilter(ro2.f(kq7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                kq7Var.a.invalidate();
                return;
        }
    }
}
