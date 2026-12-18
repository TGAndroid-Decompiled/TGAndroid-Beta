package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
public final class kga implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iia b;

    public kga(iia iiaVar, byte b) {
        this.a = b;
        this.b = iiaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                iiaVar.getClass();
                iiaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                cha chaVar = iiaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iiaVar.setTranslationY((1.0f - floatValue) * cm.M(8.0f));
                View view = iiaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                q92 q92Var = iiaVar.r0;
                if (q92Var != null) {
                    q92Var.setAlpha(floatValue * floatValue);
                }
                chaVar.setAlpha(floatValue);
                chaVar.invalidate();
                iiaVar.invalidate();
                return;
            case 2:
                iiaVar.k();
                return;
            default:
                View view2 = iiaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = j6c.s(j6c.u0(j6c.A8, iiaVar.d1), lq2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = iiaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                q92 q92Var2 = iiaVar.r0;
                if (q92Var2 != null) {
                    q92Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
        }
    }
}
