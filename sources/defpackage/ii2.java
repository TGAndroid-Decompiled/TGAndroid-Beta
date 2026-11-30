package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ii2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ii2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi2 mi2Var = (mi2) obj2;
                ki2 ki2Var = (ki2) obj;
                mi2.b(floatValue, ki2Var);
                mi2Var.a(floatValue, ki2Var, false);
                mi2Var.invalidateSelf();
                return;
            case 1:
                k6b k6bVar = (k6b) obj2;
                k6bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.invalidate();
                ((hx9) obj).invalidate();
                return;
            default:
                ((mlc) obj2).G((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
