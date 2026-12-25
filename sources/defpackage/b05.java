package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
public final class b05 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e05 b;

    public b05(e05 e05Var, byte b) {
        this.a = b;
        this.b = e05Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue;
        byte b = this.a;
        e05 e05Var = this.b;
        switch (b) {
            case 0:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e05Var.R = floatValue2;
                e05Var.d(mr2.f(floatValue2, e05Var.P[2], e05Var.Q[2]));
                e05Var.n.setTextColor(mr2.f(e05Var.R, e05Var.P[3], e05Var.Q[3]));
                int[] iArr = e05Var.P;
                int f = mr2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = e05Var.Q;
                int f2 = mr2.f(e05Var.R, f, mr2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = e05Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                cf9[] cf9VarArr = e05Var.I;
                if (cf9VarArr != null) {
                    for (cf9 cf9Var : cf9VarArr) {
                        d7c.G1(cf9Var.getBackground(), f2, false);
                    }
                }
                e05Var.invalidate();
                return;
            case 1:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e05Var.y = floatValue3;
                e05Var.h.setTranslationY(e05Var.x + floatValue3);
                e05Var.n.setTranslationY(floatValue3);
                e05Var.invalidate();
                return;
            case 2:
                e05Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e05Var.invalidate();
                return;
            default:
                e05Var.c0 = y50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                e05Var.invalidate();
                return;
        }
    }
}
