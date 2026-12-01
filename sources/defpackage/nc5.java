package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class nc5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public nc5(View view, int i, int i2, int i3, int i4, byte b) {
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
                oc5 oc5Var = (oc5) view;
                oc5Var.M = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                oc5Var.N = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                oc5Var.G.setColorFilter(new PorterDuffColorFilter(oc5Var.M, PorterDuff.Mode.MULTIPLY));
                oc5Var.F.setColor(oc5Var.M);
                oc5Var.r.setColor(oc5Var.N);
                oc5Var.K.d(yn2.o(oc5Var.N, 38));
                oc5Var.invalidate();
                return;
            case 1:
                kd5 kd5Var = (kd5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd5Var.B0 = yn2.f(floatValue, i4, i3);
                int f = yn2.f(floatValue, i2, i);
                kd5Var.D0 = f;
                kd5Var.T.setColor(f);
                if (kd5Var.S > 0.0f) {
                    kd5Var.invalidate();
                    return;
                }
                return;
            default:
                a5b a5bVar = (a5b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a5bVar.r = yn2.f(floatValue2, i4, i3);
                a5bVar.s = yn2.f(floatValue2, i2, i);
                a5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{a5bVar.r, a5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                a5bVar.invalidate();
                return;
        }
    }
}
