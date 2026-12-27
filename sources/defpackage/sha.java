package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class sha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pja b;

    public sha(pja pjaVar, byte b) {
        this.a = b;
        this.b = pjaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pja pjaVar = this.b;
        switch (b) {
            case 0:
                pjaVar.getClass();
                pjaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                kia kiaVar = pjaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pjaVar.setTranslationY((1.0f - floatValue) * an.M(8.0f));
                View view = pjaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ga2 ga2Var = pjaVar.r0;
                if (ga2Var != null) {
                    ga2Var.setAlpha(floatValue * floatValue);
                }
                kiaVar.setAlpha(floatValue);
                kiaVar.invalidate();
                pjaVar.invalidate();
                return;
            case 2:
                pjaVar.k();
                return;
            default:
                View view2 = pjaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = ord.s(ord.u0(ord.A8, pjaVar.d1), gr2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = pjaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                ga2 ga2Var2 = pjaVar.r0;
                if (ga2Var2 != null) {
                    ga2Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
