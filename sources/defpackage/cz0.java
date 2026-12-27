package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class cz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cz0(Object obj, int i, int i2, byte b) {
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
                nz0 nz0Var = (nz0) obj;
                nz0Var.W = gr2.f(1.0f, i2, i);
                nz0Var.h();
                return;
            case 1:
                ul5 ul5Var = (ul5) obj;
                ul5Var.P = i2;
                ul5Var.Q = i;
                ul5Var.J.setColorFilter(new PorterDuffColorFilter(ul5Var.P, PorterDuff.Mode.MULTIPLY));
                ul5Var.I.setColor(ul5Var.P);
                ul5Var.r.setColor(ul5Var.Q);
                ul5Var.N.d(gr2.p(ul5Var.Q, 38));
                return;
            case 2:
                pm5 pm5Var = (pm5) obj;
                pm5Var.E0 = i2;
                pm5Var.F0 = i2;
                pm5Var.G0 = i;
                pm5Var.W.setColor(i);
                if (pm5Var.V > 0.0f) {
                    pm5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((lvb) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
