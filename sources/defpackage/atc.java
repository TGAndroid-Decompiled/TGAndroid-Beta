package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class atc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dtc b;

    public atc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = dtcVar.d;
                layoutParams.x = (int) floatValue;
                ul.P3(dtcVar.c, dtcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = dtcVar.d;
                layoutParams2.y = (int) floatValue2;
                ul.P3(dtcVar.c, dtcVar.a, layoutParams2);
                return;
        }
    }
}
