package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
public final class kt4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mt4 b;

    public kt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue;
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.R = floatValue2;
                mt4Var.d(en2.f(floatValue2, mt4Var.P[2], mt4Var.Q[2]));
                mt4Var.n.setTextColor(en2.f(mt4Var.R, mt4Var.P[3], mt4Var.Q[3]));
                int[] iArr = mt4Var.P;
                int f = en2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = mt4Var.Q;
                int f2 = en2.f(mt4Var.R, f, en2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = mt4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                i39[] i39VarArr = mt4Var.I;
                if (i39VarArr != null) {
                    for (i39 i39Var : i39VarArr) {
                        ave.G1(i39Var.getBackground(), f2, false);
                    }
                }
                mt4Var.invalidate();
                return;
            case 1:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.y = floatValue3;
                mt4Var.h.setTranslationY(mt4Var.x + floatValue3);
                mt4Var.n.setTranslationY(floatValue3);
                mt4Var.invalidate();
                return;
            case 2:
                mt4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.invalidate();
                return;
            default:
                mt4Var.c0 = c50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                mt4Var.invalidate();
                return;
        }
    }
}
