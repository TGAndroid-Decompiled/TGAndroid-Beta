package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class ku5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r b;

    public ku5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * rVar.getMeasuredHeight() * 0.5f;
                rVar.z0 = floatValue;
                rVar.w.setTranslationY(floatValue + rVar.y0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rVar.B0 = floatValue2;
                su9 su9Var = rVar.Q;
                if (su9Var != null) {
                    su9Var.y(floatValue2);
                    return;
                }
                return;
        }
    }
}
