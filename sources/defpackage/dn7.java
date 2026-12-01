package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class dn7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final en7 b;

    public dn7(en7 en7Var, byte b) {
        this.a = b;
        this.b = en7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        en7 en7Var = this.b;
        switch (b) {
            case 0:
                en7Var.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en7Var.n = floatValue;
                View view = en7Var.b;
                view.setAlpha(1.0f - floatValue);
                view.setScaleX(1.0f - en7Var.n);
                view.setScaleY(1.0f - en7Var.n);
                en7Var.c.setColorFilter(new PorterDuffColorFilter(yn2.f(en7Var.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
                en7Var.a.invalidate();
                return;
        }
    }
}
