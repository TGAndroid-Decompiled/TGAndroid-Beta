package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class hd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public hd5(View view, int i, int i2, int i3, int i4, byte b) {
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
                id5 id5Var = (id5) view;
                id5Var.M = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                id5Var.N = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                id5Var.G.setColorFilter(new PorterDuffColorFilter(id5Var.M, PorterDuff.Mode.MULTIPLY));
                id5Var.F.setColor(id5Var.M);
                id5Var.r.setColor(id5Var.N);
                id5Var.K.d(lo2.o(id5Var.N, 38));
                id5Var.invalidate();
                return;
            case 1:
                ee5 ee5Var = (ee5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee5Var.B0 = lo2.f(floatValue, i4, i3);
                int f = lo2.f(floatValue, i2, i);
                ee5Var.D0 = f;
                ee5Var.T.setColor(f);
                if (ee5Var.S > 0.0f) {
                    ee5Var.invalidate();
                    return;
                }
                return;
            default:
                s5b s5bVar = (s5b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5bVar.r = lo2.f(floatValue2, i4, i3);
                s5bVar.s = lo2.f(floatValue2, i2, i);
                s5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{s5bVar.r, s5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                s5bVar.invalidate();
                return;
        }
    }
}
