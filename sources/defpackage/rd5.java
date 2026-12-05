package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;
public final class rd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final View f;

    public rd5(View view, int i, int i2, int i3, int i4, byte b) {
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
                sd5 sd5Var = (sd5) view;
                sd5Var.M = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                sd5Var.N = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sd5Var.G.setColorFilter(new PorterDuffColorFilter(sd5Var.M, PorterDuff.Mode.MULTIPLY));
                sd5Var.F.setColor(sd5Var.M);
                sd5Var.r.setColor(sd5Var.N);
                sd5Var.K.d(mo2.o(sd5Var.N, 38));
                sd5Var.invalidate();
                return;
            case 1:
                ne5 ne5Var = (ne5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.B0 = mo2.f(floatValue, i4, i3);
                int f = mo2.f(floatValue, i2, i);
                ne5Var.D0 = f;
                ne5Var.T.setColor(f);
                if (ne5Var.S > 0.0f) {
                    ne5Var.invalidate();
                    return;
                }
                return;
            default:
                h7b h7bVar = (h7b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7bVar.r = mo2.f(floatValue2, i4, i3);
                h7bVar.s = mo2.f(floatValue2, i2, i);
                h7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h7bVar.r, h7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                h7bVar.invalidate();
                return;
        }
    }
}
