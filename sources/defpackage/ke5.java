package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ke5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kd5 b;
    public final me5 c;

    public ke5(me5 me5Var, kd5 kd5Var, byte b) {
        this.a = b;
        this.c = me5Var;
        this.b = kd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        me5 me5Var = this.c;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                me5Var.O0 = null;
                kd5Var.F = false;
                kd5 kd5Var2 = me5Var.F;
                if (kd5Var2 != null) {
                    if (kd5Var2.getParent() != null) {
                        me5Var.removeView(me5Var.F);
                        me5Var.F.e();
                    }
                    me5Var.F = null;
                    return;
                }
                return;
            case 1:
                me5Var.y.e();
                me5Var.r = null;
                kd5Var.r = false;
                if (!me5Var.b) {
                    me5Var.d();
                    me5Var.E = null;
                    me5Var.d = 0L;
                }
                if (me5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                me5Var.c = f;
                me5Var.j();
                me5Var.g(false);
                if (!me5Var.b) {
                    me5Var.l0.setVisibility(8);
                    me5Var.m0.setVisibility(8);
                    me5Var.f0.setVisibility(8);
                    me5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (kd5Var.getParent() != null) {
                    me5Var.removeView(kd5Var);
                    kd5Var.e();
                    return;
                }
                return;
            default:
                if (kd5Var.getParent() != null) {
                    me5Var.removeView(kd5Var);
                    kd5Var.e();
                    return;
                }
                return;
        }
    }
}
