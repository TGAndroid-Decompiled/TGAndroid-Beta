package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class om2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public om2(Object obj, Object obj2, byte b) {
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
                sm2 sm2Var = (sm2) obj2;
                qm2 qm2Var = (qm2) obj;
                sm2.b(floatValue, qm2Var);
                sm2Var.a(floatValue, qm2Var, false);
                sm2Var.invalidateSelf();
                return;
            case 1:
                mmb mmbVar = (mmb) obj2;
                mmbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mmbVar.invalidate();
                ((bca) obj).invalidate();
                return;
            default:
                ((o4d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
