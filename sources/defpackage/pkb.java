package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class pkb extends AnimatorListenerAdapter {
    public final byte a;
    public final nlb b;

    public pkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.k2 = null;
                nlbVar.r.setTranslationY(0.0f);
                nlbVar.r.b(0.0f);
                return;
            case 1:
                nlbVar.n.removeView(nlbVar.N0);
                nlbVar.N0 = null;
                nlbVar.o2 = null;
                nlbVar.q2 = null;
                b46 b46Var = nlbVar.d1.M;
                boolean z = true;
                if (nlbVar.g0 == 1) {
                    z = false;
                }
                b46Var.b(z);
                return;
            default:
                xkb xkbVar = nlbVar.E2;
                if (xkbVar != null) {
                    if (xkbVar.getParent() != null) {
                        ((ViewGroup) nlbVar.E2.getParent()).removeView(nlbVar.E2);
                    }
                    nlbVar.E2 = null;
                }
                nlbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
