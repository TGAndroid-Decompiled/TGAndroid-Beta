package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bl8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jm8 b;

    public bl8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fl8 fl8Var;
        Runnable runnable;
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.X2 = 0.0f;
                jm8Var.V2.setAlpha(1.0f);
                jm8Var.V2.setVisibility(8);
                jm8Var.V2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                jm8Var.r2.e();
                jm8Var.l2 = jm8Var.S1;
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null && (runnable = dl8Var.x) != null) {
                    runnable.run();
                    dl8Var.x = null;
                }
                if (jm8Var.o1 && !jm8Var.Z1) {
                    nvb nvbVar = ((evb) jm8Var.u1).d;
                    if (nvbVar.y) {
                        nvbVar.y = false;
                        nvbVar.U();
                    }
                }
                if (!jm8Var.Z1 && (fl8Var = jm8Var.H2) != null) {
                    fl8Var.setVisibility(8);
                }
                jm8Var.z2 = true;
                jm8Var.invalidate();
                return;
        }
    }
}
