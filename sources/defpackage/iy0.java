package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class iy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public iy0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                ty0 ty0Var = (ty0) obj;
                ty0Var.W = lq2.f(1.0f, i2, i);
                ty0Var.h();
                return;
            case 1:
                wk5 wk5Var = (wk5) obj;
                wk5Var.P = i2;
                wk5Var.Q = i;
                wk5Var.J.setColorFilter(new PorterDuffColorFilter(wk5Var.P, PorterDuff.Mode.MULTIPLY));
                wk5Var.I.setColor(wk5Var.P);
                wk5Var.r.setColor(wk5Var.Q);
                wk5Var.N.d(lq2.o(wk5Var.Q, 38));
                return;
            case 2:
                rl5 rl5Var = (rl5) obj;
                rl5Var.E0 = i2;
                rl5Var.F0 = i2;
                rl5Var.G0 = i;
                rl5Var.W.setColor(i);
                if (rl5Var.V > 0.0f) {
                    rl5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((qtb) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
