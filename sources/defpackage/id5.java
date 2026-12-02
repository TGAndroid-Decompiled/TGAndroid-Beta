package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class id5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public id5(View view, int i, int i2, int i3, int i4, byte b) {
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
                jd5 jd5Var = (jd5) view;
                jd5Var.M = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                jd5Var.N = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                jd5Var.G.setColorFilter(new PorterDuffColorFilter(jd5Var.M, PorterDuff.Mode.MULTIPLY));
                jd5Var.F.setColor(jd5Var.M);
                jd5Var.r.setColor(jd5Var.N);
                jd5Var.K.d(lo2.o(jd5Var.N, 38));
                jd5Var.invalidate();
                return;
            case 1:
                fe5 fe5Var = (fe5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe5Var.B0 = lo2.f(floatValue, i4, i3);
                int f = lo2.f(floatValue, i2, i);
                fe5Var.D0 = f;
                fe5Var.T.setColor(f);
                if (fe5Var.S > 0.0f) {
                    fe5Var.invalidate();
                    return;
                }
                return;
            default:
                t5b t5bVar = (t5b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5bVar.r = lo2.f(floatValue2, i4, i3);
                t5bVar.s = lo2.f(floatValue2, i2, i);
                t5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{t5bVar.r, t5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                t5bVar.invalidate();
                return;
        }
    }
}
