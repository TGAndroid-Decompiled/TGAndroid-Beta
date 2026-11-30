package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ic5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hb5 b;
    public final kc5 c;

    public ic5(kc5 kc5Var, hb5 hb5Var, byte b) {
        this.a = b;
        this.c = kc5Var;
        this.b = hb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        kc5 kc5Var = this.c;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                kc5Var.O0 = null;
                hb5Var.F = false;
                hb5 hb5Var2 = kc5Var.F;
                if (hb5Var2 != null) {
                    if (hb5Var2.getParent() != null) {
                        kc5Var.removeView(kc5Var.F);
                        kc5Var.F.e();
                    }
                    kc5Var.F = null;
                    return;
                }
                return;
            case 1:
                kc5Var.y.e();
                kc5Var.r = null;
                hb5Var.r = false;
                if (!kc5Var.b) {
                    kc5Var.d();
                    kc5Var.E = null;
                    kc5Var.d = 0L;
                }
                if (kc5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                kc5Var.c = f;
                kc5Var.j();
                kc5Var.g(false);
                if (!kc5Var.b) {
                    kc5Var.l0.setVisibility(8);
                    kc5Var.m0.setVisibility(8);
                    kc5Var.f0.setVisibility(8);
                    kc5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (hb5Var.getParent() != null) {
                    kc5Var.removeView(hb5Var);
                    hb5Var.e();
                    return;
                }
                return;
            default:
                if (hb5Var.getParent() != null) {
                    kc5Var.removeView(hb5Var);
                    hb5Var.e();
                    return;
                }
                return;
        }
    }
}
