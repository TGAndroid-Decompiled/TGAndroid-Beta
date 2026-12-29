package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class rg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public rg5(View view, int i, int i2, int i3, int i4, byte b) {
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
                sg5 sg5Var = (sg5) view;
                sg5Var.P = so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                sg5Var.Q = so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sg5Var.J.setColorFilter(new PorterDuffColorFilter(sg5Var.P, PorterDuff.Mode.MULTIPLY));
                sg5Var.I.setColor(sg5Var.P);
                sg5Var.r.setColor(sg5Var.Q);
                sg5Var.N.d(so2.p(sg5Var.Q, 38));
                sg5Var.invalidate();
                return;
            case 1:
                nh5 nh5Var = (nh5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh5Var.E0 = so2.f(floatValue, i4, i3);
                int f = so2.f(floatValue, i2, i);
                nh5Var.G0 = f;
                nh5Var.W.setColor(f);
                if (nh5Var.V > 0.0f) {
                    nh5Var.invalidate();
                    return;
                }
                return;
            default:
                z9b z9bVar = (z9b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z9bVar.r = so2.f(floatValue2, i4, i3);
                z9bVar.s = so2.f(floatValue2, i2, i);
                z9bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{z9bVar.r, z9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z9bVar.invalidate();
                return;
        }
    }
}
