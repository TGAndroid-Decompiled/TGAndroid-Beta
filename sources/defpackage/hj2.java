package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class hj2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hj2(Object obj, Object obj2, byte b) {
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
                lj2 lj2Var = (lj2) obj2;
                jj2 jj2Var = (jj2) obj;
                lj2.b(floatValue, jj2Var);
                lj2Var.a(floatValue, jj2Var, false);
                lj2Var.invalidateSelf();
                return;
            case 1:
                r6b r6bVar = (r6b) obj2;
                r6bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6bVar.invalidate();
                ((px9) obj).invalidate();
                return;
            default:
                ((xlc) obj2).G((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
