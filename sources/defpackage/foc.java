package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class foc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public foc(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((j7d) ((xm8) obj2).b).d.getParent()).invalidate();
                return;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 2:
                esc escVar = (esc) obj2;
                roc rocVar = (roc) obj;
                rocVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rocVar.c();
                int i = rocVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && escVar.S) {
                    escVar.R.pause();
                    AnimatorSet animatorSet = escVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((htc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((a77) obj).invalidate();
                return;
            default:
                otc otcVar = (otc) obj2;
                int i2 = otcVar.e;
                otcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (otcVar.c - i2)) + i2);
                int i3 = otcVar.f;
                otcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (otcVar.d - i3)) + i3);
                ((bsc) obj).invalidate();
                return;
        }
    }

    public foc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
