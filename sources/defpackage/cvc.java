package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class cvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fvc b;

    public cvc(fvc fvcVar, byte b) {
        this.a = b;
        this.b = fvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fvc fvcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = fvcVar.d;
                layoutParams.x = (int) floatValue;
                bm.Q3(fvcVar.c, fvcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = fvcVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.Q3(fvcVar.c, fvcVar.a, layoutParams2);
                return;
        }
    }
}
