package defpackage;

import android.animation.ValueAnimator;
public final class gl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final il5 b;

    public gl5(il5 il5Var, byte b) {
        this.a = b;
        this.b = il5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vh1 vh1Var;
        ov ovVar;
        byte b = this.a;
        il5 il5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il5Var.x = floatValue;
                il5Var.e.setTranslationY(floatValue * nm.M(48.0f));
                il5Var.e.setPadding(0, 0, 0, (int) (il5Var.x * nm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il5Var.I = floatValue2;
                il5Var.n.setScaleX(nm.V1(0.95f, 1.0f, floatValue2));
                il5Var.n.setScaleY(nm.V1(0.95f, 1.0f, il5Var.I));
                ns1 ns1Var = il5Var.f;
                if (ns1Var != null && (vh1Var = ns1Var.a) != null && (ovVar = vh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, il5Var.I));
                    il5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, il5Var.I));
                }
                il5Var.h.setAlpha(il5Var.I);
                return;
        }
    }
}
