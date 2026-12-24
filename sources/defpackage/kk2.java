package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class kk2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public kk2(Object obj, Object obj2, byte b) {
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
                ok2 ok2Var = (ok2) obj2;
                mk2 mk2Var = (mk2) obj;
                ok2.b(floatValue, mk2Var);
                ok2Var.a(floatValue, mk2Var, false);
                ok2Var.invalidateSelf();
                return;
            case 1:
                qfb qfbVar = (qfb) obj2;
                qfbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qfbVar.invalidate();
                ((r5a) obj).invalidate();
                return;
            default:
                ((owc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
