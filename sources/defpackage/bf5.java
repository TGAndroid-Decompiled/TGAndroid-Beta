package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class bf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public bf5(View view, int i, int i2, int i3, int i4, byte b) {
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
                cf5 cf5Var = (cf5) view;
                cf5Var.M = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                cf5Var.N = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                cf5Var.G.setColorFilter(new PorterDuffColorFilter(cf5Var.M, PorterDuff.Mode.MULTIPLY));
                cf5Var.F.setColor(cf5Var.M);
                cf5Var.r.setColor(cf5Var.N);
                cf5Var.K.d(vo2.o(cf5Var.N, 38));
                cf5Var.invalidate();
                return;
            case 1:
                yf5 yf5Var = (yf5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf5Var.B0 = vo2.f(floatValue, i4, i3);
                int f = vo2.f(floatValue, i2, i);
                yf5Var.D0 = f;
                yf5Var.T.setColor(f);
                if (yf5Var.S > 0.0f) {
                    yf5Var.invalidate();
                    return;
                }
                return;
            default:
                h8b h8bVar = (h8b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h8bVar.r = vo2.f(floatValue2, i4, i3);
                h8bVar.s = vo2.f(floatValue2, i2, i);
                h8bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h8bVar.r, h8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                h8bVar.invalidate();
                return;
        }
    }
}
