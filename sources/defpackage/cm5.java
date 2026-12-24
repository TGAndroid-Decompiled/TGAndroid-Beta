package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class cm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public cm5(View view, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = view;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        View view = this.f;
        switch (b) {
            case 0:
                dm5 dm5Var = (dm5) view;
                dm5Var.P = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                dm5Var.Q = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                dm5Var.J.setColorFilter(new PorterDuffColorFilter(dm5Var.P, PorterDuff.Mode.MULTIPLY));
                dm5Var.I.setColor(dm5Var.P);
                dm5Var.r.setColor(dm5Var.Q);
                dm5Var.N.d(or2.p(dm5Var.Q, 38));
                dm5Var.invalidate();
                return;
            case 1:
                ym5 ym5Var = (ym5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym5Var.E0 = or2.f(floatValue, i4, i3);
                int f = or2.f(floatValue, i2, i);
                ym5Var.G0 = f;
                ym5Var.W.setColor(f);
                if (ym5Var.V > 0.0f) {
                    ym5Var.invalidate();
                    return;
                }
                return;
            default:
                rjb rjbVar = (rjb) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rjbVar.r = or2.f(floatValue2, i4, i3);
                rjbVar.s = or2.f(floatValue2, i2, i);
                rjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{rjbVar.r, rjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                rjbVar.invalidate();
                return;
        }
    }
}
