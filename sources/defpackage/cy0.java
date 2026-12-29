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
                ny0Var.W = so2.f(1.0f, i2, i);
                ny0Var.h();
                return;
            case 1:
                sg5 sg5Var = (sg5) obj;
                sg5Var.P = i2;
                sg5Var.Q = i;
                sg5Var.J.setColorFilter(new PorterDuffColorFilter(sg5Var.P, PorterDuff.Mode.MULTIPLY));
                sg5Var.I.setColor(sg5Var.P);
                sg5Var.r.setColor(sg5Var.Q);
                sg5Var.N.d(so2.p(sg5Var.Q, 38));
                return;
            case 2:
                nh5 nh5Var = (nh5) obj;
                nh5Var.E0 = i2;
                nh5Var.F0 = i2;
                nh5Var.G0 = i;
                nh5Var.W.setColor(i);
                if (nh5Var.V > 0.0f) {
                    nh5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((rlb) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
