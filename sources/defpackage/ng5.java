package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class ng5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public ng5(View view, int i, int i2, int i3, int i4, byte b) {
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
                og5 og5Var = (og5) view;
                og5Var.M = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                og5Var.N = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                og5Var.G.setColorFilter(new PorterDuffColorFilter(og5Var.M, PorterDuff.Mode.MULTIPLY));
                og5Var.F.setColor(og5Var.M);
                og5Var.r.setColor(og5Var.N);
                og5Var.K.d(fp2.p(og5Var.N, 38));
                og5Var.invalidate();
                return;
            case 1:
                jh5 jh5Var = (jh5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jh5Var.B0 = fp2.f(floatValue, i4, i3);
                int f = fp2.f(floatValue, i2, i);
                jh5Var.D0 = f;
                jh5Var.T.setColor(f);
                if (jh5Var.S > 0.0f) {
                    jh5Var.invalidate();
                    return;
                }
                return;
            default:
                tbb tbbVar = (tbb) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tbbVar.r = fp2.f(floatValue2, i4, i3);
                tbbVar.s = fp2.f(floatValue2, i2, i);
                tbbVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{tbbVar.r, tbbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                tbbVar.invalidate();
                return;
        }
    }
}
