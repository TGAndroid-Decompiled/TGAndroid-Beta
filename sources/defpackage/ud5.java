package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class ud5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public ud5(View view, int i, int i2, int i3, int i4, byte b) {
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
                vd5 vd5Var = (vd5) view;
                vd5Var.P = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                vd5Var.Q = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                vd5Var.J.setColorFilter(new PorterDuffColorFilter(vd5Var.P, PorterDuff.Mode.MULTIPLY));
                vd5Var.I.setColor(vd5Var.P);
                vd5Var.r.setColor(vd5Var.Q);
                vd5Var.N.d(en2.p(vd5Var.Q, 38));
                vd5Var.invalidate();
                return;
            case 1:
                qe5 qe5Var = (qe5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qe5Var.E0 = en2.f(floatValue, i4, i3);
                int f = en2.f(floatValue, i2, i);
                qe5Var.G0 = f;
                qe5Var.W.setColor(f);
                if (qe5Var.V > 0.0f) {
                    qe5Var.invalidate();
                    return;
                }
                return;
            default:
                b3b b3bVar = (b3b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b3bVar.r = en2.f(floatValue2, i4, i3);
                b3bVar.s = en2.f(floatValue2, i2, i);
                b3bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{b3bVar.r, b3bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                b3bVar.invalidate();
                return;
        }
    }
}
