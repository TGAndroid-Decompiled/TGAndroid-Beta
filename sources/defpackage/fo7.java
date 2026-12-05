package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class fo7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final go7 b;

    public fo7(go7 go7Var, byte b) {
        this.a = b;
        this.b = go7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        go7 go7Var = this.b;
        switch (b) {
            case 0:
                go7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                go7Var.n = floatValue;
                View view = go7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - go7Var.n);
                view.setScaleY(1.0f - go7Var.n);
                go7Var.c.setColorFilter(new PorterDuffColorFilter(mo2.f(go7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                go7Var.a.invalidate();
                return;
        }
    }
}
