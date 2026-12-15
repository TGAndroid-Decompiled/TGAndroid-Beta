package defpackage;

import android.animation.ValueAnimator;
public final class bh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fh5 b;

    public bh5(fh5 fh5Var, byte b) {
        this.a = b;
        this.b = fh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                fh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh5Var.i();
                dh5 dh5Var = fh5Var.a;
                if (dh5Var.getParent() != null) {
                    fh5Var.n.updateViewLayout(dh5Var, fh5Var.s);
                    return;
                }
                return;
            default:
                fh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh5 dh5Var2 = fh5Var.a;
                if (dh5Var2.getParent() != null) {
                    fh5Var.n.updateViewLayout(dh5Var2, fh5Var.s);
                    return;
                }
                return;
        }
    }
}
