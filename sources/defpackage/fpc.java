package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class fpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public fpc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(hm.L(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-hm.L(6.0f)) * floatValue);
                view2.setAlpha(f);
                return;
            case 1:
                zpc zpcVar = (zpc) obj2;
                mmc mmcVar = (mmc) obj;
                mmcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mmcVar.c();
                int i = mmcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zpcVar.S) {
                    zpcVar.R.pause();
                    AnimatorSet animatorSet = zpcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((crc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((n22) obj).invalidate();
                return;
            default:
                jrc jrcVar = (jrc) obj2;
                int i2 = jrcVar.e;
                jrcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jrcVar.c - i2)) + i2);
                int i3 = jrcVar.f;
                jrcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jrcVar.d - i3)) + i3);
                ((wpc) obj).invalidate();
                return;
        }
    }
}
