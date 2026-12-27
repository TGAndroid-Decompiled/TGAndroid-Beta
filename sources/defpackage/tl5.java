package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class tl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public tl5(View view, int i, int i2, int i3, int i4, byte b) {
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
                ul5 ul5Var = (ul5) view;
                ul5Var.P = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                ul5Var.Q = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ul5Var.J.setColorFilter(new PorterDuffColorFilter(ul5Var.P, PorterDuff.Mode.MULTIPLY));
                ul5Var.I.setColor(ul5Var.P);
                ul5Var.r.setColor(ul5Var.Q);
                ul5Var.N.d(gr2.p(ul5Var.Q, 38));
                ul5Var.invalidate();
                return;
            case 1:
                pm5 pm5Var = (pm5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm5Var.E0 = gr2.f(floatValue, i4, i3);
                int f = gr2.f(floatValue, i2, i);
                pm5Var.G0 = f;
                pm5Var.W.setColor(f);
                if (pm5Var.V > 0.0f) {
                    pm5Var.invalidate();
                    return;
                }
                return;
            default:
                kjb kjbVar = (kjb) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.r = gr2.f(floatValue2, i4, i3);
                kjbVar.s = gr2.f(floatValue2, i2, i);
                kjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{kjbVar.r, kjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                kjbVar.invalidate();
                return;
        }
    }
}
