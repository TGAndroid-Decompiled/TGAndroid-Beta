package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class gz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public gz0(Object obj, int i, int i2, byte b) {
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
                rz0 rz0Var = (rz0) obj;
                rz0Var.W = mr2.f(1.0f, i2, i);
                rz0Var.h();
                return;
            case 1:
                zl5 zl5Var = (zl5) obj;
                zl5Var.P = i2;
                zl5Var.Q = i;
                zl5Var.J.setColorFilter(new PorterDuffColorFilter(zl5Var.P, PorterDuff.Mode.MULTIPLY));
                zl5Var.I.setColor(zl5Var.P);
                zl5Var.r.setColor(zl5Var.Q);
                zl5Var.N.d(mr2.p(zl5Var.Q, 38));
                return;
            case 2:
                um5 um5Var = (um5) obj;
                um5Var.E0 = i2;
                um5Var.F0 = i2;
                um5Var.G0 = i;
                um5Var.W.setColor(i);
                if (um5Var.V > 0.0f) {
                    um5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((uub) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
