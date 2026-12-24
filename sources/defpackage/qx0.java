package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class qx0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public qx0(Object obj, int i, int i2, byte b) {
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
                by0 by0Var = (by0) obj;
                by0Var.T = fp2.f(1.0f, i2, i);
                by0Var.i();
                return;
            case 1:
                og5 og5Var = (og5) obj;
                og5Var.M = i2;
                og5Var.N = i;
                og5Var.G.setColorFilter(new PorterDuffColorFilter(og5Var.M, PorterDuff.Mode.MULTIPLY));
                og5Var.F.setColor(og5Var.M);
                og5Var.r.setColor(og5Var.N);
                og5Var.K.d(fp2.p(og5Var.N, 38));
                return;
            case 2:
                jh5 jh5Var = (jh5) obj;
                jh5Var.B0 = i2;
                jh5Var.C0 = i2;
                jh5Var.D0 = i;
                jh5Var.T.setColor(i);
                if (jh5Var.S > 0.0f) {
                    jh5Var.invalidate();
                    return;
                }
                return;
            default:
                if (i2 != i) {
                    ((xnb) obj).Q(i2, i);
                    return;
                }
                return;
        }
    }
}
