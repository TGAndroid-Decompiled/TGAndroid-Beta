package defpackage;

import android.animation.ValueAnimator;
public final class m56 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p56 b;
    public final o56 c;

    public m56(p56 p56Var, o56 o56Var, byte b) {
        this.a = b;
        this.b = p56Var;
        this.c = o56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o56 o56Var = this.c;
        p56 p56Var = this.b;
        switch (b) {
            case 0:
                o56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p56Var.invalidate();
                return;
            default:
                p56Var.getClass();
                o56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p56Var.invalidate();
                return;
        }
    }
}
