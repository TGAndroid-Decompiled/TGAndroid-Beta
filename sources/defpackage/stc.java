package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class stc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vtc b;

    public stc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = vtcVar.d;
                layoutParams.x = (int) floatValue;
                bm.Q3(vtcVar.c, vtcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = vtcVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.Q3(vtcVar.c, vtcVar.a, layoutParams2);
                return;
        }
    }
}
