package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class cj2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cj2(Object obj, Object obj2, byte b) {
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
                gj2 gj2Var = (gj2) obj2;
                ej2 ej2Var = (ej2) obj;
                gj2.b(floatValue, ej2Var);
                gj2Var.a(floatValue, ej2Var, false);
                gj2Var.invalidateSelf();
                return;
            case 1:
                s8b s8bVar = (s8b) obj2;
                s8bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8bVar.invalidate();
                ((nz9) obj).invalidate();
                return;
            default:
                ((unc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
