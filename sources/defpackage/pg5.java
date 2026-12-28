package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class pg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public pg5(View view, int i, int i2, int i3, int i4, byte b) {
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
                qg5 qg5Var = (qg5) view;
                qg5Var.P = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                qg5Var.Q = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                qg5Var.J.setColorFilter(new PorterDuffColorFilter(qg5Var.P, PorterDuff.Mode.MULTIPLY));
                qg5Var.I.setColor(qg5Var.P);
                qg5Var.r.setColor(qg5Var.Q);
                qg5Var.N.d(ro2.p(qg5Var.Q, 38));
                qg5Var.invalidate();
                return;
            case 1:
                lh5 lh5Var = (lh5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lh5Var.E0 = ro2.f(floatValue, i4, i3);
                int f = ro2.f(floatValue, i2, i);
                lh5Var.G0 = f;
                lh5Var.W.setColor(f);
                if (lh5Var.V > 0.0f) {
                    lh5Var.invalidate();
                    return;
                }
                return;
            default:
                g8b g8bVar = (g8b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g8bVar.r = ro2.f(floatValue2, i4, i3);
                g8bVar.s = ro2.f(floatValue2, i2, i);
                g8bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{g8bVar.r, g8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                g8bVar.invalidate();
                return;
        }
    }
}
