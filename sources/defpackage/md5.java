package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class md5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mc5 b;
    public final od5 c;

    public md5(od5 od5Var, mc5 mc5Var, byte b) {
        this.a = b;
        this.c = od5Var;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        od5 od5Var = this.c;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                od5Var.O0 = null;
                mc5Var.F = false;
                mc5 mc5Var2 = od5Var.F;
                if (mc5Var2 != null) {
                    if (mc5Var2.getParent() != null) {
                        od5Var.removeView(od5Var.F);
                        od5Var.F.e();
                    }
                    od5Var.F = null;
                    return;
                }
                return;
            case 1:
                od5Var.y.e();
                od5Var.r = null;
                mc5Var.r = false;
                if (!od5Var.b) {
                    od5Var.d();
                    od5Var.E = null;
                    od5Var.d = 0L;
                }
                if (od5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                od5Var.c = f;
                od5Var.j();
                od5Var.g(false);
                if (!od5Var.b) {
                    od5Var.l0.setVisibility(8);
                    od5Var.m0.setVisibility(8);
                    od5Var.f0.setVisibility(8);
                    od5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (mc5Var.getParent() != null) {
                    od5Var.removeView(mc5Var);
                    mc5Var.e();
                    return;
                }
                return;
            default:
                if (mc5Var.getParent() != null) {
                    od5Var.removeView(mc5Var);
                    mc5Var.e();
                    return;
                }
                return;
        }
    }
}
