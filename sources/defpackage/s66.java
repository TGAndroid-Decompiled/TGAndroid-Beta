package defpackage;

import android.animation.ValueAnimator;
public final class s66 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v66 b;
    public final u66 c;

    public s66(v66 v66Var, u66 u66Var, byte b) {
        this.a = b;
        this.b = v66Var;
        this.c = u66Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u66 u66Var = this.c;
        v66 v66Var = this.b;
        switch (b) {
            case 0:
                u66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v66Var.invalidate();
                return;
            default:
                v66Var.getClass();
                u66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v66Var.invalidate();
                return;
        }
    }
}
