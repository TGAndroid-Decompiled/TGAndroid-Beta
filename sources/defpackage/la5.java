package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class la5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public la5(View view, int i, int i2, int i3, int i4, byte b) {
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
                ma5 ma5Var = (ma5) view;
                ma5Var.M = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                ma5Var.N = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ma5Var.G.setColorFilter(new PorterDuffColorFilter(ma5Var.M, PorterDuff.Mode.MULTIPLY));
                ma5Var.F.setColor(ma5Var.M);
                ma5Var.r.setColor(ma5Var.N);
                ma5Var.K.d(en2.o(ma5Var.N, 38));
                ma5Var.invalidate();
                return;
            case 1:
                hb5 hb5Var = (hb5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb5Var.B0 = en2.f(floatValue, i4, i3);
                int f = en2.f(floatValue, i2, i);
                hb5Var.D0 = f;
                hb5Var.T.setColor(f);
                if (hb5Var.S > 0.0f) {
                    hb5Var.invalidate();
                    return;
                }
                return;
            default:
                p2b p2bVar = (p2b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p2bVar.r = en2.f(floatValue2, i4, i3);
                p2bVar.s = en2.f(floatValue2, i2, i);
                p2bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{p2bVar.r, p2bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                p2bVar.invalidate();
                return;
        }
    }
}
