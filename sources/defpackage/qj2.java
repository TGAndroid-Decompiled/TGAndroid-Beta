package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class qj2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public qj2(Object obj, Object obj2, byte b) {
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
                uj2 uj2Var = (uj2) obj2;
                sj2 sj2Var = (sj2) obj;
                uj2.b(floatValue, sj2Var);
                uj2Var.a(floatValue, sj2Var, false);
                uj2Var.invalidateSelf();
                return;
            case 1:
                p9b p9bVar = (p9b) obj2;
                p9bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p9bVar.invalidate();
                ((h0a) obj).invalidate();
                return;
            default:
                ((woc) obj2).E((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
