package defpackage;

import android.animation.ValueAnimator;
public final class r46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u46 b;
    public final t46 c;

    public r46(u46 u46Var, t46 t46Var, byte b) {
        this.a = b;
        this.b = u46Var;
        this.c = t46Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t46 t46Var = this.c;
        u46 u46Var = this.b;
        switch (b) {
            case 0:
                t46Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u46Var.invalidate();
                return;
            default:
                u46Var.getClass();
                t46Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u46Var.invalidate();
                return;
        }
    }
}
