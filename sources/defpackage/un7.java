package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class un7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vn7 b;

    public un7(vn7 vn7Var, byte b) {
        this.a = b;
        this.b = vn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vn7 vn7Var = this.b;
        switch (b) {
            case 0:
                vn7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn7Var.n = floatValue;
                View view = vn7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - vn7Var.n);
                view.setScaleY(1.0f - vn7Var.n);
                vn7Var.c.setColorFilter(new PorterDuffColorFilter(mo2.f(vn7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                vn7Var.a.invalidate();
                return;
        }
    }
}
