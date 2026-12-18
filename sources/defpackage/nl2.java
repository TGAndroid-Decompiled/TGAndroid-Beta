package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class nl2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public nl2(Object obj, Object obj2, byte b) {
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
                rl2 rl2Var = (rl2) obj2;
                pl2 pl2Var = (pl2) obj;
                rl2.b(floatValue, pl2Var);
                rl2Var.a(floatValue, pl2Var, false);
                rl2Var.invalidateSelf();
                return;
            case 1:
                nlb nlbVar = (nlb) obj2;
                nlbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nlbVar.invalidate();
                ((nba) obj).invalidate();
                return;
            default:
                ((p3d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
