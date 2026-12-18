package defpackage;

import android.animation.ValueAnimator;
public final class d7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f7c b;

    public d7c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f7cVar.a.setStyleMorphProgress(floatValue);
                f7cVar.x = floatValue;
                f7cVar.requestLayout();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f7cVar.s = floatValue2;
                f7cVar.x = floatValue2;
                f7cVar.requestLayout();
                f7cVar.invalidate();
                return;
        }
    }
}
