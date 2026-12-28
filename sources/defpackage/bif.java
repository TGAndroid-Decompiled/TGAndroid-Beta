package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class bif implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eif b;

    public bif(eif eifVar, byte b) {
        this.a = b;
        this.b = eifVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eif eifVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = eifVar.d;
                layoutParams.x = (int) floatValue;
                nm.S3(eifVar.c, eifVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = eifVar.d;
                layoutParams2.y = (int) floatValue2;
                nm.S3(eifVar.c, eifVar.a, layoutParams2);
                return;
        }
    }
}
