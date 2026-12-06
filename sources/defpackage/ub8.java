package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ub8 extends AnimatorListenerAdapter {
    public final byte a;
    public final dd8 b;

    public ub8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yb8 yb8Var;
        Runnable runnable;
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.T2 = 0.0f;
                dd8Var.R2.setAlpha(1.0f);
                dd8Var.R2.setVisibility(8);
                dd8Var.R2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                dd8Var.n2.e();
                dd8Var.h2 = dd8Var.O1;
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null && (runnable = wb8Var.x) != null) {
                    runnable.run();
                    wb8Var.x = null;
                }
                if (dd8Var.k1 && !dd8Var.V1) {
                    dkb dkbVar = ((ujb) dd8Var.q1).d;
                    if (dkbVar.y) {
                        dkbVar.y = false;
                        dkbVar.U();
                    }
                }
                if (!dd8Var.V1 && (yb8Var = dd8Var.D2) != null) {
                    yb8Var.setVisibility(8);
                }
                dd8Var.v2 = true;
                dd8Var.invalidate();
                return;
        }
    }
}
