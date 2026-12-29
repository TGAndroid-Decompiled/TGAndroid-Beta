package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ukb extends AnimatorListenerAdapter {
    public final byte a;
    public final rlb b;

    public ukb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.n2 = null;
                rlbVar.r.setTranslationY(0.0f);
                rlbVar.r.b(0.0f);
                return;
            case 1:
                rlbVar.n.removeView(rlbVar.Q0);
                rlbVar.Q0 = null;
                rlbVar.r2 = null;
                rlbVar.t2 = null;
                o46 o46Var = rlbVar.g1.P;
                boolean z = true;
                if (rlbVar.j0 == 1) {
                    z = false;
                }
                o46Var.b(z);
                return;
            default:
                clb clbVar = rlbVar.H2;
                if (clbVar != null) {
                    if (clbVar.getParent() != null) {
                        ((ViewGroup) rlbVar.H2.getParent()).removeView(rlbVar.H2);
                    }
                    rlbVar.H2 = null;
                }
                rlbVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
