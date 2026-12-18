package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class vk5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public vk5(View view, int i, int i2, int i3, int i4, byte b) {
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
                wk5 wk5Var = (wk5) view;
                wk5Var.P = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                wk5Var.Q = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                wk5Var.J.setColorFilter(new PorterDuffColorFilter(wk5Var.P, PorterDuff.Mode.MULTIPLY));
                wk5Var.I.setColor(wk5Var.P);
                wk5Var.r.setColor(wk5Var.Q);
                wk5Var.N.d(lq2.o(wk5Var.Q, 38));
                wk5Var.invalidate();
                return;
            case 1:
                rl5 rl5Var = (rl5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl5Var.E0 = lq2.f(floatValue, i4, i3);
                int f = lq2.f(floatValue, i2, i);
                rl5Var.G0 = f;
                rl5Var.W.setColor(f);
                if (rl5Var.V > 0.0f) {
                    rl5Var.invalidate();
                    return;
                }
                return;
            default:
                thb thbVar = (thb) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                thbVar.r = lq2.f(floatValue2, i4, i3);
                thbVar.s = lq2.f(floatValue2, i2, i);
                thbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{thbVar.r, thbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                thbVar.invalidate();
                return;
        }
    }
}
