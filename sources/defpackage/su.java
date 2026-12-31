package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.l;
public final class su implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l b;

    public su(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.V(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lVar.d1 = floatValue;
                lVar.u0.setTranslationY(((1.0f - floatValue) * pm.M(51.0f)) + lVar.t0);
                return;
        }
    }
}
