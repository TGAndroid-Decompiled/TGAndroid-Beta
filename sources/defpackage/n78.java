package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n78 extends AnimatorListenerAdapter {
    public final byte a;
    public final x88 b;

    public n78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        r78 r78Var;
        Runnable runnable;
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                x88Var.j3 = 0.0f;
                x88Var.h3.setAlpha(1.0f);
                x88Var.h3.setVisibility(8);
                x88Var.h3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                x88Var.D2.e();
                x88Var.x2 = x88Var.e2;
                p78 p78Var = x88Var.R1;
                if (p78Var != null && (runnable = p78Var.x) != null) {
                    runnable.run();
                    p78Var.x = null;
                }
                if (x88Var.A1 && !x88Var.l2) {
                    lfb lfbVar = ((cfb) x88Var.G1).d;
                    if (lfbVar.y) {
                        lfbVar.y = false;
                        lfbVar.U();
                    }
                }
                if (!x88Var.l2 && (r78Var = x88Var.T2) != null) {
                    r78Var.setVisibility(8);
                }
                x88Var.L2 = true;
                x88Var.invalidate();
                return;
        }
    }
}
