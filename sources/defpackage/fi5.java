package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final nh5 b;
    public final hi5 c;

    public fi5(hi5 hi5Var, nh5 nh5Var, byte b) {
        this.a = b;
        this.c = hi5Var;
        this.b = nh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        hi5 hi5Var = this.c;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                hi5Var.R0 = null;
                nh5Var.I = false;
                nh5 nh5Var2 = hi5Var.I;
                if (nh5Var2 != null) {
                    if (nh5Var2.getParent() != null) {
                        hi5Var.removeView(hi5Var.I);
                        hi5Var.I.e();
                    }
                    hi5Var.I = null;
                    return;
                }
                return;
            case 1:
                hi5Var.y.e();
                hi5Var.r = null;
                nh5Var.r = false;
                if (!hi5Var.b) {
                    hi5Var.d();
                    hi5Var.H = null;
                    hi5Var.d = 0L;
                }
                if (hi5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hi5Var.c = f;
                hi5Var.j();
                hi5Var.g(false);
                if (!hi5Var.b) {
                    hi5Var.o0.setVisibility(8);
                    hi5Var.p0.setVisibility(8);
                    hi5Var.i0.setVisibility(8);
                    hi5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (nh5Var.getParent() != null) {
                    hi5Var.removeView(nh5Var);
                    nh5Var.e();
                    return;
                }
                return;
            default:
                if (nh5Var.getParent() != null) {
                    hi5Var.removeView(nh5Var);
                    nh5Var.e();
                    return;
                }
                return;
        }
    }
}
