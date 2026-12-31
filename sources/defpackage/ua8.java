package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ua8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xb8 b;

    public ua8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xa8 xa8Var;
        Runnable runnable;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.X2 = 0.0f;
                xb8Var.V2.setAlpha(1.0f);
                xb8Var.V2.setVisibility(8);
                xb8Var.V2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                xb8Var.r2.e();
                xb8Var.l2 = xb8Var.S1;
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null && (runnable = wa8Var.x) != null) {
                    runnable.run();
                    wa8Var.x = null;
                }
                if (xb8Var.o1 && !xb8Var.Z1) {
                    efb efbVar = ((web) xb8Var.u1).d;
                    if (efbVar.y) {
                        efbVar.y = false;
                        efbVar.U();
                    }
                }
                if (!xb8Var.Z1 && (xa8Var = xb8Var.H2) != null) {
                    xa8Var.setVisibility(8);
                }
                xb8Var.z2 = true;
                xb8Var.invalidate();
                return;
        }
    }
}
