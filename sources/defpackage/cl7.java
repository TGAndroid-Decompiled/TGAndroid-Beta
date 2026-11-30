package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class cl7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dl7 b;

    public cl7(dl7 dl7Var, byte b) {
        this.a = b;
        this.b = dl7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dl7 dl7Var = this.b;
        switch (b) {
            case 0:
                dl7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl7Var.n = floatValue;
                View view = dl7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - dl7Var.n);
                view.setScaleY(1.0f - dl7Var.n);
                dl7Var.c.setColorFilter(new PorterDuffColorFilter(en2.f(dl7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                dl7Var.a.invalidate();
                return;
        }
    }
}
