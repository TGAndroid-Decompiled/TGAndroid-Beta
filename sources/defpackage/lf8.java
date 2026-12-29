package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tg8 b;

    public lf8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pf8 pf8Var;
        Runnable runnable;
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.X2 = 0.0f;
                tg8Var.V2.setAlpha(1.0f);
                tg8Var.V2.setVisibility(8);
                tg8Var.V2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                tg8Var.r2.e();
                tg8Var.l2 = tg8Var.S1;
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null && (runnable = nf8Var.x) != null) {
                    runnable.run();
                    nf8Var.x = null;
                }
                if (tg8Var.o1 && !tg8Var.Z1) {
                    lmb lmbVar = ((cmb) tg8Var.u1).d;
                    if (lmbVar.y) {
                        lmbVar.y = false;
                        lmbVar.U();
                    }
                }
                if (!tg8Var.Z1 && (pf8Var = tg8Var.H2) != null) {
                    pf8Var.setVisibility(8);
                }
                tg8Var.z2 = true;
                tg8Var.invalidate();
                return;
        }
    }
}
