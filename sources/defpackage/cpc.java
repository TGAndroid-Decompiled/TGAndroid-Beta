package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class cpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fpc b;

    public cpc(fpc fpcVar, byte b) {
        this.a = b;
        this.b = fpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fpc fpcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = fpcVar.d;
                layoutParams.x = (int) floatValue;
                hl.O3(fpcVar.c, fpcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = fpcVar.d;
                layoutParams2.y = (int) floatValue2;
                hl.O3(fpcVar.c, fpcVar.a, layoutParams2);
                return;
        }
    }
}
