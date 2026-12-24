package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jn8 b;

    public bm8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fm8 fm8Var;
        Runnable runnable;
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.X2 = 0.0f;
                jn8Var.V2.setAlpha(1.0f);
                jn8Var.V2.setVisibility(8);
                jn8Var.V2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                jn8Var.r2.e();
                jn8Var.l2 = jn8Var.S1;
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null && (runnable = dm8Var.x) != null) {
                    runnable.run();
                    dm8Var.x = null;
                }
                if (jn8Var.o1 && !jn8Var.Z1) {
                    lwb lwbVar = ((cwb) jn8Var.u1).d;
                    if (lwbVar.y) {
                        lwbVar.y = false;
                        lwbVar.U();
                    }
                }
                if (!jn8Var.Z1 && (fm8Var = jn8Var.H2) != null) {
                    fm8Var.setVisibility(8);
                }
                jn8Var.z2 = true;
                jn8Var.invalidate();
                return;
        }
    }
}
