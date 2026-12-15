package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ef8 b;

    public vd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zd8 zd8Var;
        Runnable runnable;
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.U2 = 0.0f;
                ef8Var.S2.setAlpha(1.0f);
                ef8Var.S2.setVisibility(8);
                ef8Var.S2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                ef8Var.o2.e();
                ef8Var.i2 = ef8Var.P1;
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null && (runnable = xd8Var.x) != null) {
                    runnable.run();
                    xd8Var.x = null;
                }
                if (ef8Var.l1 && !ef8Var.W1) {
                    nmb nmbVar = ((emb) ef8Var.r1).d;
                    if (nmbVar.y) {
                        nmbVar.y = false;
                        nmbVar.U();
                    }
                }
                if (!ef8Var.W1 && (zd8Var = ef8Var.E2) != null) {
                    zd8Var.setVisibility(8);
                }
                ef8Var.w2 = true;
                ef8Var.invalidate();
                return;
        }
    }
}
