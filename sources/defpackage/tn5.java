package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tn5 extends AnimatorListenerAdapter {
    public final byte a;
    public final um5 b;
    public final vn5 c;

    public tn5(vn5 vn5Var, um5 um5Var, byte b) {
        this.a = b;
        this.c = vn5Var;
        this.b = um5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        vn5 vn5Var = this.c;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                vn5Var.R0 = null;
                um5Var.I = false;
                um5 um5Var2 = vn5Var.I;
                if (um5Var2 != null) {
                    if (um5Var2.getParent() != null) {
                        vn5Var.removeView(vn5Var.I);
                        vn5Var.I.e();
                    }
                    vn5Var.I = null;
                    return;
                }
                return;
            case 1:
                vn5Var.y.e();
                vn5Var.r = null;
                um5Var.r = false;
                if (!vn5Var.b) {
                    vn5Var.d();
                    vn5Var.H = null;
                    vn5Var.d = 0L;
                }
                if (vn5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vn5Var.c = f;
                vn5Var.j();
                vn5Var.g(false);
                if (!vn5Var.b) {
                    vn5Var.o0.setVisibility(8);
                    vn5Var.p0.setVisibility(8);
                    vn5Var.i0.setVisibility(8);
                    vn5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (um5Var.getParent() != null) {
                    vn5Var.removeView(um5Var);
                    um5Var.e();
                    return;
                }
                return;
            default:
                if (um5Var.getParent() != null) {
                    vn5Var.removeView(um5Var);
                    um5Var.e();
                    return;
                }
                return;
        }
    }
}
