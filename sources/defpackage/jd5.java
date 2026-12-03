package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class jd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public jd5(View view, int i, int i2, int i3, int i4, byte b) {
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
                kd5 kd5Var = (kd5) view;
                kd5Var.M = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                kd5Var.N = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                kd5Var.G.setColorFilter(new PorterDuffColorFilter(kd5Var.M, PorterDuff.Mode.MULTIPLY));
                kd5Var.F.setColor(kd5Var.M);
                kd5Var.r.setColor(kd5Var.N);
                kd5Var.K.d(mo2.o(kd5Var.N, 38));
                kd5Var.invalidate();
                return;
            case 1:
                ge5 ge5Var = (ge5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ge5Var.B0 = mo2.f(floatValue, i4, i3);
                int f = mo2.f(floatValue, i2, i);
                ge5Var.D0 = f;
                ge5Var.T.setColor(f);
                if (ge5Var.S > 0.0f) {
                    ge5Var.invalidate();
                    return;
                }
                return;
            default:
                t5b t5bVar = (t5b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5bVar.r = mo2.f(floatValue2, i4, i3);
                t5bVar.s = mo2.f(floatValue2, i2, i);
                t5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{t5bVar.r, t5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                t5bVar.invalidate();
                return;
        }
    }
}
