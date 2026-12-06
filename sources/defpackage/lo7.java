package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class lo7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mo7 b;

    public lo7(mo7 mo7Var, byte b) {
        this.a = b;
        this.b = mo7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mo7 mo7Var = this.b;
        switch (b) {
            case 0:
                mo7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo7Var.n = floatValue;
                View view = mo7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - mo7Var.n);
                view.setScaleY(1.0f - mo7Var.n);
                mo7Var.c.setColorFilter(new PorterDuffColorFilter(qo2.f(mo7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                mo7Var.a.invalidate();
                return;
        }
    }
}
