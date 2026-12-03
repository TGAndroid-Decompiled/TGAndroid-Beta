package defpackage;

import android.animation.ValueAnimator;
public final class he5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final le5 b;

    public he5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le5Var.i();
                je5 je5Var = le5Var.a;
                if (je5Var.getParent() != null) {
                    le5Var.n.updateViewLayout(je5Var, le5Var.s);
                    return;
                }
                return;
            default:
                le5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                je5 je5Var2 = le5Var.a;
                if (je5Var2.getParent() != null) {
                    le5Var.n.updateViewLayout(je5Var2, le5Var.s);
                    return;
                }
                return;
        }
    }
}
