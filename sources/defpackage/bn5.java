package defpackage;

import android.animation.ValueAnimator;
public final class bn5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fn5 b;

    public bn5(fn5 fn5Var, byte b) {
        this.a = b;
        this.b = fn5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn5 fn5Var = this.b;
        switch (b) {
            case 0:
                fn5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn5Var.i();
                dn5 dn5Var = fn5Var.a;
                if (dn5Var.getParent() != null) {
                    fn5Var.n.updateViewLayout(dn5Var, fn5Var.s);
                    return;
                }
                return;
            default:
                fn5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dn5 dn5Var2 = fn5Var.a;
                if (dn5Var2.getParent() != null) {
                    fn5Var.n.updateViewLayout(dn5Var2, fn5Var.s);
                    return;
                }
                return;
        }
    }
}
