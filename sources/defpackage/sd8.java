package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bf8 b;

    public sd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wd8 wd8Var;
        Runnable runnable;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.U2 = 0.0f;
                bf8Var.S2.setAlpha(1.0f);
                bf8Var.S2.setVisibility(8);
                bf8Var.S2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                bf8Var.o2.e();
                bf8Var.i2 = bf8Var.P1;
                ud8 ud8Var = bf8Var.C1;
                if (ud8Var != null && (runnable = ud8Var.x) != null) {
                    runnable.run();
                    ud8Var.x = null;
                }
                if (bf8Var.l1 && !bf8Var.W1) {
                    gmb gmbVar = ((xlb) bf8Var.r1).d;
                    if (gmbVar.y) {
                        gmbVar.y = false;
                        gmbVar.U();
                    }
                }
                if (!bf8Var.W1 && (wd8Var = bf8Var.E2) != null) {
                    wd8Var.setVisibility(8);
                }
                bf8Var.w2 = true;
                bf8Var.invalidate();
                return;
        }
    }
}
