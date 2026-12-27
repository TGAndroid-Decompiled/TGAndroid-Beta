package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class pre implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sre b;

    public pre(sre sreVar, byte b) {
        this.a = b;
        this.b = sreVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sre sreVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = sreVar.d;
                layoutParams.x = (int) floatValue;
                an.S3(sreVar.c, sreVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = sreVar.d;
                layoutParams2.y = (int) floatValue2;
                an.S3(sreVar.c, sreVar.a, layoutParams2);
                return;
        }
    }
}
