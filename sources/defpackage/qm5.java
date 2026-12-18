package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rl5 b;
    public final sm5 c;

    public qm5(sm5 sm5Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.c = sm5Var;
        this.b = rl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        sm5 sm5Var = this.c;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                sm5Var.R0 = null;
                rl5Var.I = false;
                rl5 rl5Var2 = sm5Var.I;
                if (rl5Var2 != null) {
                    if (rl5Var2.getParent() != null) {
                        sm5Var.removeView(sm5Var.I);
                        sm5Var.I.e();
                    }
                    sm5Var.I = null;
                    return;
                }
                return;
            case 1:
                sm5Var.y.e();
                sm5Var.r = null;
                rl5Var.r = false;
                if (!sm5Var.b) {
                    sm5Var.d();
                    sm5Var.H = null;
                    sm5Var.d = 0L;
                }
                if (sm5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                sm5Var.c = f;
                sm5Var.j();
                sm5Var.g(false);
                if (!sm5Var.b) {
                    sm5Var.o0.setVisibility(8);
                    sm5Var.p0.setVisibility(8);
                    sm5Var.i0.setVisibility(8);
                    sm5Var.j0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (rl5Var.getParent() != null) {
                    sm5Var.removeView(rl5Var);
                    rl5Var.e();
                    return;
                }
                return;
            default:
                if (rl5Var.getParent() != null) {
                    sm5Var.removeView(rl5Var);
                    rl5Var.e();
                    return;
                }
                return;
        }
    }
}
