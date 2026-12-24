package defpackage;

import android.animation.ValueAnimator;
public final class e9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g9c b;

    public e9c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g9cVar.a.setStyleMorphProgress(floatValue);
                g9cVar.x = floatValue;
                g9cVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g9cVar.s = floatValue2;
                g9cVar.x = floatValue2;
                g9cVar.requestLayout();
                g9cVar.invalidate();
                return;
        }
    }
}
