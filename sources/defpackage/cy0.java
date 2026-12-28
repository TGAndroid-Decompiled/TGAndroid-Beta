package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class cy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cy0(Object obj, int i, int i2, byte b) {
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
                ny0 ny0Var = (ny0) obj;
                ny0Var.W = ro2.f(1.0f, i2, i);
                ny0Var.h();
                return;
            case 1:
                qg5 qg5Var = (qg5) obj;
                qg5Var.P = i2;
                qg5Var.Q = i;
                qg5Var.J.setColorFilter(new PorterDuffColorFilter(qg5Var.P, PorterDuff.Mode.MULTIPLY));
                qg5Var.I.setColor(qg5Var.P);
                qg5Var.r.setColor(qg5Var.Q);
                qg5Var.N.d(ro2.p(qg5Var.Q, 38));
                return;
            case 2:
                lh5 lh5Var = (lh5) obj;
                lh5Var.E0 = i2;
                lh5Var.F0 = i2;
                lh5Var.G0 = i;
                lh5Var.W.setColor(i);
                if (lh5Var.V > 0.0f) {
                    lh5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((xjb) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
