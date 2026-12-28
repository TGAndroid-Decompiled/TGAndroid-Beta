package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class uj2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public uj2(Object obj, Object obj2, byte b) {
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
                yj2 yj2Var = (yj2) obj2;
                wj2 wj2Var = (wj2) obj;
                yj2.b(floatValue, wj2Var);
                yj2Var.a(floatValue, wj2Var, false);
                yj2Var.invalidateSelf();
                return;
            case 1:
                wbb wbbVar = (wbb) obj2;
                wbbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wbbVar.invalidate();
                ((b3a) obj).invalidate();
                return;
            default:
                ((tff) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
