package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zd8 b;

    public qc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        uc8 uc8Var;
        Runnable runnable;
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.T2 = 0.0f;
                zd8Var.R2.setAlpha(1.0f);
                zd8Var.R2.setVisibility(8);
                zd8Var.R2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                zd8Var.n2.e();
                zd8Var.h2 = zd8Var.O1;
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null && (runnable = sc8Var.x) != null) {
                    runnable.run();
                    sc8Var.x = null;
                }
                if (zd8Var.k1 && !zd8Var.V1) {
                    ukb ukbVar = ((lkb) zd8Var.q1).d;
                    if (ukbVar.y) {
                        ukbVar.y = false;
                        ukbVar.U();
                    }
                }
                if (!zd8Var.V1 && (uc8Var = zd8Var.D2) != null) {
                    uc8Var.setVisibility(8);
                }
                zd8Var.v2 = true;
                zd8Var.invalidate();
                return;
        }
    }
}
