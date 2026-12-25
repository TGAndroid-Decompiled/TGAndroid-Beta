package defpackage;

import android.animation.ValueAnimator;
public final class mo1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wx1 b;
    public final do1 c;

    public mo1(wx1 wx1Var, do1 do1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = do1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        do1 do1Var = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.ia = cn.M(30.0f) * floatValue;
                wx1Var.T7();
                do1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.ia = cn.M(30.0f) * floatValue2;
                wx1Var.T7();
                wx1Var.V7();
                do1Var.setAlpha(floatValue2);
                return;
        }
    }
}
